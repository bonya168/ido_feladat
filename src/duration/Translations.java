package duration;

import java.util.HashMap;
import java.util.Map;

public class Translations {
    private static final Map<String, Map<Unit, String[]>> MAPPINGS = new HashMap<>();
    private static final Map<String, String> CONNECTORS = new HashMap<>();
    private static final Map<String, Map<String, String>> MESSAGES = new HashMap<>();

    static {
        // English mappings
        Map<Unit, String[]> en = new HashMap<>();
        en.put(Unit.YEAR, new String[]{"year", "years"});
        en.put(Unit.DAY, new String[]{"day", "days"});
        en.put(Unit.HOUR, new String[]{"hour", "hours"});
        en.put(Unit.MINUTE, new String[]{"minute", "minutes"});
        en.put(Unit.SECOND, new String[]{"second", "seconds"});
        MAPPINGS.put("en", en);

        // Hungarian mappings
        Map<Unit, String[]> hu = new HashMap<>();
        hu.put(Unit.YEAR, new String[]{"év", "év"});
        hu.put(Unit.DAY, new String[]{"nap", "nap"});
        hu.put(Unit.HOUR, new String[]{"óra", "óra"});
        hu.put(Unit.MINUTE, new String[]{"perc", "perc"});
        hu.put(Unit.SECOND, new String[]{"másodperc", "másodperc"});
        MAPPINGS.put("hu", hu);

        // Add connectors and special words
        CONNECTORS.put("en_and", "and");
        CONNECTORS.put("hu_and", "és");
        CONNECTORS.put("en_now", "now");
        CONNECTORS.put("hu_now", "most");

        // Messages for console instructions
        Map<String, String> enMessages = new HashMap<>();
        enMessages.put("welcome", "Welcome! Please choose your preferred language for output:");
        enMessages.put("choose_language", "Type 'en' for English or 'hu' for Hungarian:");
        enMessages.put("invalid_choice", "Invalid choice. Defaulting to English ('en').");
        enMessages.put("language_set", "Language set to: %s");
        enMessages.put("switch_info", "You can switch language anytime by typing 'lang en' or 'lang hu'.");
        enMessages.put("enter_seconds", "Enter seconds (non-negative number), 'stop' to exit, or 'lang <code>' to switch language: ");
        enMessages.put("exiting", "Exiting...");
        enMessages.put("invalid_language", "Invalid language code. Use 'en' or 'hu'.");
        enMessages.put("non_negative", "Please enter a non-negative number.");
        enMessages.put("invalid_input", "Invalid input. Please enter a number, 'stop', or 'lang <code>'.");
        enMessages.put("formatted_duration", "Formatted duration: ");
        enMessages.put("language_english", "English");
        enMessages.put("language_hungarian", "Hungarian");
        MESSAGES.put("en", enMessages);

        Map<String, String> huMessages = new HashMap<>();
        huMessages.put("welcome", "Üdvözöljük! Válassza ki a kívánt nyelvet a kimenethez:");
        huMessages.put("choose_language", "Írja be 'en' az angolhoz vagy 'hu' a magyarhoz:");
        huMessages.put("invalid_choice", "Érvénytelen választás. Alapértelmezett az angol ('en').");
        huMessages.put("language_set", "Nyelv beállítva: %s");
        huMessages.put("switch_info", "Bármikor válthat nyelvet a 'lang en' vagy 'lang hu' beírásával.");
        huMessages.put("enter_seconds", "Adjon meg másodperceket (nem negatív szám), 'stop' a kilépéshez, vagy 'lang <kód>' a nyelv váltásához: ");
        huMessages.put("exiting", "Kilépés...");
        huMessages.put("invalid_language", "Érvénytelen nyelvkód. Használja az 'en' vagy 'hu' kódot.");
        huMessages.put("non_negative", "Kérjük, adjon meg egy nem negatív számot.");
        huMessages.put("invalid_input", "Érvénytelen bemenet. Kérjük, adjon meg egy számot, 'stop'-ot, vagy 'lang <kód>'-ot.");
        huMessages.put("formatted_duration", "Formázott időtartam: ");
        huMessages.put("language_english", "angol");
        huMessages.put("language_hungarian", "magyar");
        MESSAGES.put("hu", huMessages);
    }

    public static String getUnitName(Unit unit, long quantity, String language) {
        Map<Unit, String[]> langMap = MAPPINGS.getOrDefault(language, MAPPINGS.get("en"));
        String[] names = langMap.get(unit);
        if (names == null) {
            throw new IllegalArgumentException("No translation for unit: " + unit);
        }
        return names[quantity == 1 ? 0 : 1];
    }

    public static String getAnd(String language) {
        return CONNECTORS.getOrDefault(language + "_and", "and");
    }

    public static String getNow(String language) {
        return CONNECTORS.getOrDefault(language + "_now", "now");
    }

    public static String getMessage(String key, String language) {
        Map<String, String> langMessages = MESSAGES.getOrDefault(language, MESSAGES.get("en"));
        return langMessages.getOrDefault(key, "Missing translation for: " + key);
    }

    public static String getLanguageName(String langCode, String currentLanguage) {
        String key = "language_" + (langCode.equals("en") ? "english" : "hungarian");
        return getMessage(key, currentLanguage);
    }
}
