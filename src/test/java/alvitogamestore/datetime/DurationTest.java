package alvitogamestore.datetime;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;

public class DurationTest {
    @Test
    void create() {
        Duration duration1 = Duration.ofDays(10);
        Duration duration2 = Duration.ofHours(10);
        Duration duration3 = Duration.ofMinutes(10);
        Duration duration4 = Duration.ofSeconds(10);
        Duration duration5 = Duration.ofMillis(10);
        Duration duration6 = Duration.ofNanos(10);

        System.out.println(duration1);
        System.out.println(duration2);
        System.out.println(duration3);
        System.out.println(duration4);
        System.out.println(duration5);
        System.out.println(duration6);
    }

    @Test
    void get() {
        Duration duration = Duration.ofHours(10);

        System.out.println(duration.toDays());
        System.out.println(duration.toHours());
        System.out.println(duration.toMinutes());
        System.out.println(duration.toSeconds());
        System.out.println(duration.toMillis());
        System.out.println(duration.toNanos());
    }

    @Test
    void calculate() {
        Duration duration1 = Duration.between(LocalDateTime.now(), LocalDateTime.now(ZoneId.of("US/Central")));
        System.out.println(duration1.toHours());
        System.out.println(duration1.toMinutes());

        Duration duration2 = Duration.between(LocalDateTime.now(ZoneId.of("GMT")), LocalDateTime.now());
        System.out.println(duration2.toHours());
        System.out.println(duration2.toMinutes());

        Duration duration3 = Duration.between(LocalTime.of(18, 30), LocalTime.of(23, 30));
        System.out.println(duration3.toHours());
        System.out.println(duration3.toMinutes());
    }
}
