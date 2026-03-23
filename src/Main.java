import duration.DurationFormatter;
import duration.Translations;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String language = "en"; // Default to English

        // Initial language selection (in default English)
        System.out.println(Translations.getMessage("welcome", language));
        System.out.println(Translations.getMessage("choose_language", language));
        String initialInput = scanner.nextLine().trim().toLowerCase();
        if (initialInput.equals("hu") || initialInput.equals("en")) {
            language = initialInput;
        } else {
            System.out.println(Translations.getMessage("invalid_choice", language));
        }

        // Print language set message in the new language
        String langName = Translations.getLanguageName(language, language);
        System.out.printf(Translations.getMessage("language_set", language) + "\n", langName);
        System.out.println(Translations.getMessage("switch_info", language));

        // Interactive loop
        while (true) {
            System.out.print(Translations.getMessage("enter_seconds", language));
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("stop")) {
                System.out.println(Translations.getMessage("exiting", language));
                break;
            } else if (input.startsWith("lang ")) {
                String newLang = input.substring(5).trim();
                if (newLang.equals("en") || newLang.equals("hu")) {
                    language = newLang;
                    langName = Translations.getLanguageName(language, language);
                    System.out.printf(Translations.getMessage("language_set", language) + "\n", langName);
                } else {
                    System.out.println(Translations.getMessage("invalid_language", language));
                }
                continue;
            }

            try {
                long seconds = Long.parseLong(input);
                if (seconds < 0) {
                    System.out.println(Translations.getMessage("non_negative", language));
                    continue;
                }
                String formatted = DurationFormatter.format(seconds, language);
                System.out.println(Translations.getMessage("formatted_duration", language) + formatted);
            } catch (NumberFormatException e) {
                System.out.println(Translations.getMessage("invalid_input", language));
            }
        }
        scanner.close();
    }
}