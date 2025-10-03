package alvitogamestore.datetime;

import org.junit.jupiter.api.Test;

import java.time.*;

public class ClockTest {
    @Test
    void create() {
        Clock clock1 = Clock.systemUTC();
        System.out.println(clock1);

        Clock clock2 = Clock.systemDefaultZone();
        System.out.println(clock2);

        Clock clock3 = Clock.system(ZoneId.of("US/Central"));
        System.out.println(clock3);
    }

    @Test
    void instant() throws InterruptedException {
        Clock clock = Clock.system(ZoneId.of("Asia/Jakarta"));

        Instant instant1 = clock.instant();
        System.out.println(instant1);

        Thread.sleep(1_000);

        Instant instant2 = clock.instant();
        System.out.println(instant2);

        Thread.sleep(1_000);
    }

    @Test
    void dateAndTimeFromClock() {
        Clock clock = Clock.system(ZoneId.of("US/Central"));

        Year year = Year.now(clock);
        YearMonth yearMonth = YearMonth.now(clock);
        MonthDay monthDay = MonthDay.now(clock);
        LocalDate localDate = LocalDate.now(clock);
        LocalTime localTime = LocalTime.now(clock);
        LocalDateTime localDateTime = LocalDateTime.now(clock);
        ZonedDateTime zonedDateTime = ZonedDateTime.now(clock);
        OffsetTime offsetTime = OffsetTime.now(clock);
        OffsetDateTime offsetDateTime = OffsetDateTime.now(clock);

        System.out.println(year);
        System.out.println(yearMonth);
        System.out.println(monthDay);
        System.out.println(localDate);
        System.out.println(localTime);
        System.out.println(localDateTime);
        System.out.println(zonedDateTime);
        System.out.println(offsetTime);
        System.out.println(offsetDateTime);
    }
}
