package alvitogamestore.datetime;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

public class ZonedDateTimeTest {
    @Test
    void create() {
        ZonedDateTime zonedDateTime1 = ZonedDateTime.now(); // Default zone
        ZonedDateTime zonedDateTime2 = ZonedDateTime.now(ZoneId.of("GMT"));
        ZonedDateTime zonedDateTime3 = ZonedDateTime.now(ZoneId.of("GMT"));
        ZonedDateTime zonedDateTime4 = ZonedDateTime.now(ZoneOffset.ofHours(5));
        ZonedDateTime zonedDateTime5 = ZonedDateTime.of(LocalDateTime.now(), ZoneOffset.of("+07:00"));

        System.out.println(zonedDateTime1);
        System.out.println(zonedDateTime2);
        System.out.println(zonedDateTime3);
        System.out.println(zonedDateTime4);
        System.out.println(zonedDateTime5);
    }

    @Test
    void parse() {
        ZonedDateTime zonedDateTime1 = ZonedDateTime.parse("2003-01-02T18:30:00+07:00[Asia/Jakarta]"); // Zone offset yang dimasukkan akan di hiraukan, melainkan zone offset nya mengikuti ZoneId nya
        ZonedDateTime zonedDateTime2 = ZonedDateTime.parse("2003-01-02T18:30:00+05:00");

        System.out.println(zonedDateTime1);
        System.out.println(zonedDateTime2);
    }

    @Test
    void with() {
        ZonedDateTime zonedDateTime1 = ZonedDateTime.now();
        System.out.println(zonedDateTime1);

        ZonedDateTime zonedDateTime2 = zonedDateTime1.withZoneSameLocal(ZoneId.of("US/Central"));
        ZonedDateTime zonedDateTime3 = zonedDateTime1.withZoneSameInstant(ZoneId.of("US/Central"));
        ZonedDateTime zonedDateTime4 = zonedDateTime1.withZoneSameInstant(ZoneId.of("GMT"));

        System.out.println(zonedDateTime2);
        System.out.println(zonedDateTime3);
        System.out.println(zonedDateTime4);
    }
}
