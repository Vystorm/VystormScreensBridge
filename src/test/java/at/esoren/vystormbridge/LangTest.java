package at.esoren.vystormbridge;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Test;

/** The seven language files: same keys and placeholders; every key the code uses exists. */
class LangTest {
    static final List<String> LANGUAGES = List.of("en", "de", "fr", "it", "pt_br", "ru", "zh_cn");
    private static final Pattern PLACEHOLDER = Pattern.compile("\\{[a-z_-]+}");
    /** Key literals passed around before they reach lang (ternaries, helpers): any "state.x", "cmd.x" ... literal. */
    private static final Pattern LITERAL = Pattern.compile("\"((?:state|status|nav|cmd|switch)\\.[a-z0-9_.-]+)\"");
    private static final Pattern USED = Pattern.compile("lang(?:\\(\\))?\\.(?:send|plain|component|ref)\\((?:[^,()]+,\\s*)?\"([a-z0-9_.-]+)\"");

    static YamlConfiguration load(String code) { return YamlConfiguration.loadConfiguration(new File("src/main/resources/lang/" + code + ".yml")); }

    private static Set<String> placeholders(String text) {
        Set<String> found = new TreeSet<>();
        for (Matcher m = PLACEHOLDER.matcher(text); m.find(); ) found.add(m.group());
        return found;
    }

    @Test void givenEveryTranslation_whenComparedWithEnglish_thenKeysAndPlaceholdersMatch() {
        YamlConfiguration en = load("en");
        assertFalse(en.getKeys(true).isEmpty());
        for (String code : LANGUAGES) {
            YamlConfiguration lang = load(code);
            assertEquals(en.getKeys(true), lang.getKeys(true), code);
            for (String key : en.getKeys(true)) {
                if (en.isConfigurationSection(key)) continue;
                assertFalse(lang.getString(key, "").isBlank(), code + " " + key);
                assertEquals(placeholders(en.getString(key)), placeholders(lang.getString(key)), code + " " + key);
            }
        }
    }

    @Test void givenSources_whenKeysUsed_thenEnglishHasThem() throws IOException {
        YamlConfiguration en = load("en");
        Set<String> used = new TreeSet<>();
        try (Stream<Path> files = Files.walk(Path.of("src/main/java"))) {
            for (Path file : files.filter(p -> p.toString().endsWith(".java")).toList()) {
                Matcher m = USED.matcher(Files.readString(file));
                while (m.find()) used.add(m.group(1));
                Matcher literal = LITERAL.matcher(Files.readString(file));
                while (literal.find()) used.add(literal.group(1));
            }
        }
        for (Navigation kind : Navigation.values()) used.add(kind.langKey);
        for (Adapter adapter : Adapter.BUILT_IN) used.add("switch." + adapter.langKey());
        assertTrue(used.size() > 10, used.toString());
        for (String key : used) if (!key.endsWith(".")) assertTrue(en.contains(key), "missing in en.yml: " + key);
    }
}
