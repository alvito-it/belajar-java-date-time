package alvitogamestore.datetime;

import org.junit.jupiter.api.Test;

import java.time.*;

public class OffsetTest {
    @Test
    void createOffsetTime() {
        OffsetTime offsetTime1 = OffsetTime.now();
        OffsetTime offsetTime2 = OffsetTime.now(ZoneId.of("US/Central"));
        OffsetTime offsetTime3 = OffsetTime.of(18, 30, 0, 0, ZoneOffset.ofHours(7));
        OffsetTime offsetTime4 = OffsetTime.parse("18:30:00+07:00");

        System.out.println(offsetTime1);
        System.out.println(offsetTime2);
        System.out.println(offsetTime3);
        System.out.println(offsetTime4);
    }

    @Test
    void createOffsetDateTime() {
        OffsetDateTime offsetDateTime1 = OffsetDateTime.now();
        OffsetDateTime offsetDateTime2 = OffsetDateTime.now(ZoneId.of("GMT"));
        OffsetDateTime offsetDateTime3 = OffsetDateTime.of(LocalDateTime.now(), ZoneOffset.ofHours(7));
        OffsetDateTime offsetDateTime4 = OffsetDateTime.parse("2003-01-02T18:30:00+07:00");

        System.out.println(offsetDateTime1);
        System.out.println(offsetDateTime2);
        System.out.println(offsetDateTime3);
        System.out.println(offsetDateTime4);
    }

    @Test
    void timeConversion() {
        LocalTime localtime = LocalTime.now();
        System.out.println(localtime);

        OffsetTime offsetTime = localtime.atOffset(ZoneOffset.ofHours(7));
        System.out.println(offsetTime);

        LocalTime localTimeBack = offsetTime.toLocalTime();
        System.out.println(localTimeBack);
    }

    @Test
    void dateTimeConversion() {
        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println(localDateTime);

        OffsetDateTime offsetDateTime = localDateTime.atOffset(ZoneOffset.ofHours(-7));
        System.out.println(offsetDateTime);

        LocalDateTime localDateTimeBack = offsetDateTime.toLocalDateTime();
        System.out.println(localDateTimeBack);
    }
}
