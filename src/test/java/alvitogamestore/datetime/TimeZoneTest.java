package alvitogamestore.datetime;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class TimeZoneTest {
    @Test
    void create() {
        String timeZoneDefault = TimeZone.getDefault().getID();
        System.out.println(timeZoneDefault);

        System.out.println("================================");

        String[] timeZones = TimeZone.getAvailableIDs();
        Arrays.asList(timeZones).forEach(System.out::println);

        System.out.println("================================");

        String timeZoneUSCentral = TimeZone.getTimeZone("US/Central").getID();
        System.out.println(timeZoneUSCentral);
    }

    @Test
    void date() {
        Date date = new Date();
        System.out.println(date.toString());
        System.out.println(date.toGMTString());
    }

    @Test
    void calendar() {
        Calendar calendarJakarta = Calendar.getInstance(); // default timezone
        Calendar calendarUSCentral = Calendar.getInstance(TimeZone.getTimeZone("US/Central"));

        System.out.println(calendarJakarta.get(Calendar.HOUR_OF_DAY));
        System.out.println(calendarUSCentral.get(Calendar.HOUR_OF_DAY));

        calendarJakarta.setTimeZone(TimeZone.getTimeZone("GMT"));
        System.out.println(calendarJakarta.get(Calendar.HOUR_OF_DAY));
    }
}
