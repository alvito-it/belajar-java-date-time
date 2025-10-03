package alvitogamestore.datetime;

import org.junit.jupiter.api.Test;

import java.time.*;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class LegacyDateTimeTest {
    @Test
    void conversionFromLegacy() {
        Date date = new Date();
        System.out.println(date);
        Instant instantDate = date.toInstant();
        System.out.println(instantDate);

        Calendar calendar = Calendar.getInstance();
        System.out.println(calendar);
        Instant instantCalendar = calendar.toInstant();
        System.out.println(instantCalendar);

        TimeZone timeZone = TimeZone.getDefault();
        System.out.println(timeZone);
        ZoneId zoneId = timeZone.toZoneId();
        System.out.println(zoneId);
    }

    @Test
    void conversionToLegacy() {
        ZonedDateTime zonedDateTime = ZonedDateTime.now();
        System.out.println(zonedDateTime);
        Date date = Date.from(zonedDateTime.toInstant());
        System.out.println(date);

        Calendar calendar = GregorianCalendar.from(zonedDateTime);
        System.out.println(calendar);

        ZoneId zoneId = ZoneId.systemDefault();
        TimeZone timeZone = TimeZone.getTimeZone(zoneId);
        System.out.println(timeZone);
    }
}
