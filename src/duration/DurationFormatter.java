package duration;

import java.util.ArrayList;
import java.util.List;

public class DurationFormatter {
    public static String format(long seconds, String language) {
        if (seconds == 0) {
            return Translations.getNow(language);
        }
        if (seconds < 0) {
            throw new IllegalArgumentException("Seconds must be non-negative");
        }

        List<String> components = new ArrayList<>();
        long remaining = seconds;
        for (Unit unit : Unit.values()) {
            long value = remaining / unit.getSeconds();
            if (value > 0) {
                String unitName = Translations.getUnitName(unit, value, language);
                components.add(value + " " + unitName);
                remaining -= value * unit.getSeconds();
            }
        }

        return joinComponents(components, language);
    }

    public static String format(long seconds) {
        return format(seconds, "en");
    }

    private static String joinComponents(List<String> components, String language) {
        int size = components.size();
        if (size == 0) {
            return Translations.getNow(language);
        } else if (size == 1) {
            return components.get(0);
        } else if (size == 2) {
            return components.get(0) + " " + Translations.getAnd(language) + " " + components.get(1);
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < size - 1; i++) {
                sb.append(components.get(i)).append(", ");
            }
            sb.delete(sb.length() - 2, sb.length()); // Remove trailing ", "
            sb.append(" ")
                    .append(Translations.getAnd(language))
                    .append(" ")
                    .append(components.get(size - 1));
            return sb.toString();

        }
    }
}
