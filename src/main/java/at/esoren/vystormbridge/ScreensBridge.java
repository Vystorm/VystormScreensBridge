package at.esoren.vystormbridge;

import Vystorm.vystorm_core.compat.InventoryCompat;
import Vystorm.vystorm_core.screen.MenuBridge;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;

/**
 * The bridge Core asks for every chest menu of a plugin without Core. Only loaded after the capability check, because
 * it names {@link MenuBridge}, which older Cores do not have.
 */
final class ScreensBridge implements MenuBridge {
    private final BridgePlugin plugin;

    ScreensBridge(BridgePlugin plugin) { this.plugin = plugin; }

    static void install(BridgePlugin plugin) {
        plugin.core().gui().screens().bridge(plugin, new ScreensBridge(plugin));
    }

    @Override
    public boolean accepts(Menu menu) {
        String owner = menu.owner().getName();
        List<String> chain = chain(InventoryCompat.menuHolder(menu.top()));
        String title = plainTitle(menu.view());
        Decision.Slots slots = slots(menu.top());
        Decision decision = Decision.decide(plugin.settings(), owner, chain, title, plugin.learned(), slots);
        plugin.record(owner, decision);
        if (plugin.settings().logDecisions())
            plugin.getLogger().info("Menu of " + owner + " (" + (chain.isEmpty() ? "no holder" : chain.get(0)) + ", \"" + title + "\", "
                    + menu.top().getSize() + " slots; " + slots.describe() + "): " + (decision.screen() ? "screen" : "chest") + " [" + decision.reason() + "]");
        return decision.screen();
    }

    @Override
    public Tile tile(Menu menu, int slot, ItemStack item, Tile tile) {
        Navigation kind = Navigation.classify(item.getType().name(), PlainTextComponentSerializer.plainText().serialize(tile.name()));
        if (kind == null) return tile;
        List<Component> lore = new ArrayList<>();
        lore.add(tile.name());
        lore.addAll(tile.lore());
        return new Tile(plugin.lang().component(menu.player(), kind.langKey), lore, tile.hidden());
    }

    @Override
    public void handedOver(Menu menu, HandOver reason) {
        String owner = menu.owner().getName();
        plugin.handedOver(owner);
        if (reason != HandOver.UNCANCELLED_CLICK || !plugin.settings().learnStorage()) return;
        List<String> chain = chain(InventoryCompat.menuHolder(menu.top()));
        plugin.learn(Decision.storageKey(owner, chain, plainTitle(menu.view())));
    }

    /** The top inventory's contents for the input-window rule; unknown when they cannot be read. */
    static Decision.Slots slots(org.bukkit.inventory.Inventory top) {
        try {
            ItemStack[] items = top.getContents();
            return Decision.Slots.of(items.length,
                    slot -> items[slot] == null || items[slot].getType().isAir() || items[slot].getAmount() <= 0,
                    slot -> items[slot].getType().name().endsWith("GLASS_PANE"),
                    slot -> named(items[slot]));
        } catch (RuntimeException | LinkageError failure) {
            return Decision.Slots.UNKNOWN;
        }
    }

    private static boolean named(ItemStack item) {
        if (!item.hasItemMeta()) return false;
        var meta = item.getItemMeta();
        if (meta == null) return false;
        if (meta.hasDisplayName() || meta.hasLore()) return true;
        try { return meta.hasItemName(); } catch (LinkageError older) { return false; }
    }

    /** The holder's class, its superclasses and interfaces (names), most specific first; empty without a holder. */
    static List<String> chain(Object holder) {
        if (holder == null) return List.of();
        Set<String> names = new LinkedHashSet<>();
        List<Class<?>> todo = new ArrayList<>();
        todo.add(holder.getClass());
        for (int i = 0; i < todo.size(); i++) {
            Class<?> type = todo.get(i);
            if (type == null || type == Object.class || !names.add(type.getName())) continue;
            todo.add(type.getSuperclass());
            todo.addAll(List.of(type.getInterfaces()));
        }
        names.remove("org.bukkit.inventory.InventoryHolder");
        return List.copyOf(names);
    }

    /** The view's title as plain text. Reflection: InventoryView is a class on 1.20.6 and an interface later. */
    static String plainTitle(InventoryView view) {
        if (view == null) return "";
        try {
            Object title = InventoryView.class.getMethod("title").invoke(view);
            if (title instanceof Component component) return PlainTextComponentSerializer.plainText().serialize(component);
        } catch (ReflectiveOperationException | RuntimeException | LinkageError ignored) { }
        try {
            Object title = InventoryView.class.getMethod("getTitle").invoke(view);
            return title == null ? "" : title.toString().replaceAll("§.", "");
        } catch (ReflectiveOperationException | RuntimeException | LinkageError failure) {
            return "";
        }
    }
}
