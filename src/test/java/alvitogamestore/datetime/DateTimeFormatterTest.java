package alvitogamestore.datetime;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateTimeFormatterTest {
    @Test
    void parsing() {
        // LocalDate localDate = LocalDate.parse("2003 01 02"); // ERROR

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy MM dd");
        LocalDate localDate = LocalDate.parse("2003 01 02", formatter);
        System.out.println(localDate);
    }

    @Test
    void formatting() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy MM dd");

        LocalDate localDate = LocalDate.of(2003, Month.JANUARY, 2);
        String localDateFormat = localDate.format(formatter);
        System.out.println(localDateFormat);
    }

    @Test
    void defaultFormatter() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy MM dd");

        LocalDate localDate = LocalDate.parse("2003 01 02", formatter);
        String localDateFormat = localDate.format(DateTimeFormatter.ISO_LOCAL_DATE);

        System.out.println(localDateFormat);
    }

    @Test
    void i18n() {
        Locale locale = new Locale("id", "ID");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy MMMM dd", locale);

        LocalDate localDate = LocalDate.now();
        String localDateFormat = localDate.format(formatter);

        System.out.println(localDateFormat);
    }
}
