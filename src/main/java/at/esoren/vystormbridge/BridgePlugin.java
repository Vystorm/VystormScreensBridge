package at.esoren.vystormbridge;

import Vystorm.vystorm_core.API;
import Vystorm.vystorm_core.CoreApi;
import Vystorm.vystorm_core.lang.Lang;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Vystorm Screens Bridge: chest menus of popular plugins (and, optionally, of any other plugin) as Vystorm shader menus.
 * The other plugin keeps its real chest open on the server and gets every click as before; see Core's
 * {@code screen.MenuBridge} for the safety rules.
 */
public final class BridgePlugin extends JavaPlugin implements TabExecutor {
    static final String CAPABILITY = "screen-bridge";
    static final String ADMIN = "vystormbridge.admin";

    private API core;
    private Lang lang;
    private volatile Settings settings;
    private volatile MenuSettings menuSettings;
    private CommandMenuService commandMenus;
    /** Menus that let an item through once: they stay chests (learned.yml). */
    private final Set<String> learned = Collections.synchronizedSet(new LinkedHashSet<>());
    private final Map<String, AtomicInteger> screens = new ConcurrentHashMap<>(), chests = new ConcurrentHashMap<>(),
            handOvers = new ConcurrentHashMap<>();

    @Override
    public void onEnable() {
        saveDefaultConfig();
        if (!CoreApi.has(CAPABILITY)) {
            getLogger().warning("Vystorm Screens Bridge needs Vystorm Core 0.87.0 or newer (menu bridges). All menus stay chests until Core is updated.");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }
        core = CoreApi.api().orElseThrow();
        lang = core.lang().register(this);
        loadSettings();
        loadLearned();
        ScreensBridge.install(this);
        commandMenus = new CommandMenuService(this, core, lang, Sources.live(getLogger()), Player::performCommand, CommandMenuService::installed);
        commandMenus.register();
        var command = getCommand("screensbridge");
        if (command != null) { command.setExecutor(this); command.setTabCompleter(this); }
        try {
            var config = core.settings().config();
            config.register(this, "config.yml", this::loadSettings);
            for (Adapter adapter : Adapter.BUILT_IN)
                config.feature(this, adapter.configPath() + ".enabled", lang.ref("switch." + adapter.langKey()), lang.ref("switch.adapter-description"));
            config.feature(this, "other-plugins.enabled", lang.ref("switch.other-plugins"), lang.ref("switch.other-plugins-description"));
            config.feature(this, "chest-for-input-windows", lang.ref("switch.input-windows"), lang.ref("switch.input-windows-description"));
            config.label(this, "learn-storage-menus", lang.ref("switch.learn-storage"), lang.ref("switch.learn-storage-description"));
            config.label(this, "log-decisions", lang.ref("switch.log-decisions"), lang.ref("switch.log-decisions-description"));
            for (CommandMenu menu : CommandMenus.BUILT_IN)
                config.feature(this, menu.configPath() + ".enabled", lang.ref("cmd." + menu.key() + ".switch"), lang.ref("cmd.switch-description"));
            config.feature(this, MenuSettings.OWN_WINDOWS, lang.ref("cmd.windows-switch"), lang.ref("cmd.windows-switch-description"));
        } catch (RuntimeException | LinkageError failure) { getLogger().fine("Config editor not registered: " + failure); }
        getLogger().info("Shader menus for: " + String.join(", ", installed()) + (settings.otherPlugins() ? " and other plugins" : ""));
        List<String> menus = CommandMenus.BUILT_IN.stream().filter(commandMenus::available).map(m -> m.plugin() + " (/" + m.command() + ")").toList();
        if (!menus.isEmpty()) getLogger().info("Command menus for: " + String.join(", ", menus));
    }

    @Override
    public void onDisable() { if (core != null) saveLearned(); }

    API core() { return core; }
    Lang lang() { return lang; }
    Settings settings() { return settings; }
    MenuSettings menuSettings() { return menuSettings; }
    Set<String> learned() { return learned; }

    void loadSettings() {
        reloadConfig();
        settings = Settings.read(getConfig());
        menuSettings = MenuSettings.read(getConfig());
    }

    /** The supported plugins that are installed on this server. */
    List<String> installed() {
        return Adapter.BUILT_IN.stream().map(Adapter::plugin).filter(name -> Bukkit.getPluginManager().getPlugin(name) != null).toList();
    }

    void record(String owner, Decision decision) {
        (decision.screen() ? screens : chests).computeIfAbsent(owner, k -> new AtomicInteger()).incrementAndGet();
    }

    void handedOver(String owner) { handOvers.computeIfAbsent(owner, k -> new AtomicInteger()).incrementAndGet(); }

    void learn(String key) {
        if (!learned.add(key)) return;
        getLogger().info("A menu (" + key + ") lets players move items: it opens as a chest from now on. /screensbridge forget resets this.");
        saveLearned();
    }

    private File learnedFile() { return new File(getDataFolder(), "learned.yml"); }

    private void loadLearned() {
        learned.clear();
        File file = learnedFile();
        if (file.isFile()) learned.addAll(YamlConfiguration.loadConfiguration(file).getStringList("storage-menus"));
    }

    private void saveLearned() {
        YamlConfiguration yaml = new YamlConfiguration();
        synchronized (learned) { yaml.set("storage-menus", List.copyOf(learned)); }
        try { yaml.save(learnedFile()); }
        catch (IOException failure) { getLogger().warning("learned.yml could not be written: " + failure.getMessage()); }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission(ADMIN)) { lang.send(sender, "no-permission"); return true; }
        String sub = args.length == 0 ? "status" : args[0].toLowerCase(java.util.Locale.ROOT);
        switch (sub) {
            case "reload" -> { loadSettings(); loadLearned(); lang.send(sender, "reloaded"); }
            case "forget" -> { int count = learned.size(); learned.clear(); saveLearned(); lang.send(sender, "forgotten", "count", count); }
            case "status" -> status(sender);
            default -> lang.send(sender, "usage", "label", label);
        }
        return true;
    }

    private void status(CommandSender sender) {
        lang.send(sender, "status.header");
        for (Adapter adapter : Adapter.BUILT_IN) {
            boolean present = Bukkit.getPluginManager().getPlugin(adapter.plugin()) != null;
            lang.send(sender, "status.plugin", "plugin", adapter.plugin(),
                    "state", lang.plain(sender, settings.enabled(adapter) ? "state.active" : "state.inactive"),
                    "installed", lang.plain(sender, present ? "state.installed" : "state.missing"),
                    "screens", count(screens, adapter.plugin()), "chests", count(chests, adapter.plugin()),
                    "handovers", count(handOvers, adapter.plugin()));
        }
        Map<String, Integer> others = new TreeMap<>();
        screens.forEach((owner, n) -> { if (Adapter.of(owner) == null) others.put(owner, n.get()); });
        lang.send(sender, "status.other", "state", lang.plain(sender, settings.otherPlugins() ? "state.active" : "state.inactive"),
                "plugins", others.isEmpty() ? "-" : others.toString());
        for (CommandMenu menu : CommandMenus.BUILT_IN) {
            boolean present = Bukkit.getPluginManager().getPlugin(menu.plugin()) != null;
            lang.send(sender, "status.menu", "plugin", menu.plugin(),
                    "state", lang.plain(sender, menuSettings.enabled(menu) ? "state.active" : "state.inactive"),
                    "installed", lang.plain(sender, present ? "state.installed" : "state.missing"), "command", menu.command());
        }
        lang.send(sender, "status.learned", "count", learned.size(), "menus", learned.isEmpty() ? "-" : String.join(", ", learned));
    }

    private static int count(Map<String, AtomicInteger> map, String plugin) {
        AtomicInteger n = map.get(plugin);
        return n == null ? 0 : n.get();
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length != 1 || !sender.hasPermission(ADMIN)) return List.of();
        return List.of("status", "reload", "forget").stream().filter(s -> s.startsWith(args[0].toLowerCase(java.util.Locale.ROOT))).toList();
    }
}
