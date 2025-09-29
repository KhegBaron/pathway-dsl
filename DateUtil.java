import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateUtil {
    public static LocalDate parseDate(String s) {
        if (s == null) return null;
        String t = s.trim();
        if (t.isEmpty() || t.equalsIgnoreCase("N/A") || t.equalsIgnoreCase("NA")) return null;
        // expects YYYY-MM-DD
        return LocalDate.parse(t);
    }

    public static long daysBetween(LocalDate a, LocalDate b) {
        return ChronoUnit.DAYS.between(a, b);
    }
}
