package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtils {
    // Format used for inputting into date fields (may need adjustment per site)
    public static String formatForInput(LocalDate date) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return date.format(fmt);
    }

    public static String getFutureDateString(int daysFromToday) {
        LocalDate d = LocalDate.now().plusDays(daysFromToday);
        return formatForInput(d);
    }

    public static String getChildDOB_12yrs1month() {
        LocalDate d = LocalDate.now().minusYears(12).minusMonths(1);
        return formatForInput(d);
    }
}
