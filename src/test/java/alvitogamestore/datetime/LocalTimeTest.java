package alvitogamestore.datetime;

import org.junit.jupiter.api.Test;

import java.time.LocalTime;

public class LocalTimeTest {
    @Test
    void create() {
        LocalTime localTime1 = LocalTime.now();
        LocalTime localTime2 = LocalTime.of(18, 30, 20);
        LocalTime localTime3 = LocalTime.parse("21:30");

        System.out.println(localTime1);
        System.out.println(localTime2);
        System.out.println(localTime3);
    }

    @Test
    void with() {
        LocalTime localTime1 = LocalTime.now();
        LocalTime localTime2 = localTime1.withHour(6);
        LocalTime localTime3 = localTime1.withHour(6).withMinute(30);

        System.out.println(localTime1);
        System.out.println(localTime2);
        System.out.println(localTime3);
    }

    @Test
    void modify() {
        LocalTime localTime1 = LocalTime.now();
        LocalTime localTime2 = localTime1.plusHours(8);
        LocalTime localTime3 = localTime1.minusHours(7).minusMinutes(10).plusSeconds(20);

        System.out.println(localTime1);
        System.out.println(localTime2);
        System.out.println(localTime3);
    }

    @Test
    void get() {
        LocalTime localTime = LocalTime.of(18, 30);

        System.out.println(localTime.getHour());
        System.out.println(localTime.getMinute());
        System.out.println(localTime.getSecond());
        System.out.println(localTime.getNano());
    }
}
