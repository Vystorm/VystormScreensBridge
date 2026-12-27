package Vystorm.vystorm_core.screen.menus;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Test;

/**
 * The texts a command menu shows: the add-on's own {@code cmd.<key>.*} (its lang files) and the shared framework
 * texts from Vystorm Core ({@code menu-addons.*} in Core's bundle). Same keys and placeholders in all languages.
 */
class LangTest {
    static final List<String> LANGUAGES = List.of("en", "de", "fr", "es", "it", "pt_br", "ru", "zh_cn", "nl", "pl", "id", "ja", "ko", "tr", "vi", "el");
    private static final Pattern PLACEHOLDER = Pattern.compile("\\{[a-z_-]+}");

    /** Core's shared texts plus every command add-on's menu texts, as one file (keys as the menus look them up). */
    static YamlConfiguration load(String code) {
        YamlConfiguration merged = new YamlConfiguration();
        YamlConfiguration core = YamlConfiguration.loadConfiguration(new InputStreamReader(
                LangTest.class.getResourceAsStream("/lang/" + code + ".yml"), StandardCharsets.UTF_8));
        ConfigurationSection shared = core.getConfigurationSection("menu-addons");
        assertNotNull(shared, "Core " + code + " has menu-addons");
        for (String key : shared.getKeys(true)) if (!shared.isConfigurationSection(key)) merged.set(key, shared.get(key));
        for (CommandMenu menu : CommandMenus.BUILT_IN) {
            YamlConfiguration own = addon(menu.key(), code);
            for (String key : own.getKeys(true)) if (!own.isConfigurationSection(key)) merged.set(key, own.get(key));
        }
        return merged;
    }

    static YamlConfiguration addon(String key, String code) {
        File file = AddonsTest.root().resolve("addons/" + key + "/src/main/resources/lang/" + code + ".yml").toFile();
        assertTrue(file.isFile(), file.toString());
        return YamlConfiguration.loadConfiguration(file);
    }

    private static Set<String> placeholders(String text) {
        Set<String> found = new TreeSet<>();
        for (Matcher m = PLACEHOLDER.matcher(text); m.find(); ) found.add(m.group());
        return found;
    }

    @Test void givenEveryAddonsTranslations_whenComparedWithEnglish_thenKeysAndPlaceholdersMatchAndOnlyItsOwnMenu() {
        for (CommandMenu menu : CommandMenus.BUILT_IN) {
            YamlConfiguration en = addon(menu.key(), "en");
            assertEquals(Set.of("cmd"), en.getKeys(false), menu.key());
            assertEquals(Set.of(menu.key()), en.getConfigurationSection("cmd").getKeys(false), "only its own menu: " + menu.key());
            for (String code : LANGUAGES) {
                YamlConfiguration lang = addon(menu.key(), code);
                assertEquals(en.getKeys(true), lang.getKeys(true), menu.key() + " " + code);
                for (String key : en.getKeys(true)) {
                    if (en.isConfigurationSection(key)) continue;
                    assertFalse(lang.getString(key, "").isBlank(), code + " " + key);
                    assertEquals(placeholders(en.getString(key)), placeholders(lang.getString(key)), code + " " + key);
                }
            }
        }
    }

    @Test void givenNavigation_whenLookedUp_thenCoreHasEveryLabel() {
        for (String code : LANGUAGES) {
            YamlConfiguration lang = load(code);
            for (Navigation kind : Navigation.values()) assertTrue(lang.contains(kind.langKey), code + " " + kind.langKey);
        }
    }
}
