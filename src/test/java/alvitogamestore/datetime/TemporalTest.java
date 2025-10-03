package alvitogamestore.datetime;

import org.junit.jupiter.api.Test;

import java.time.*;
import java.time.temporal.*;
import java.util.ArrayList;
import java.util.List;

public class TemporalTest {
    @Test
    void createTemporal() {
        Temporal temporal1 = LocalDate.now();
        Temporal temporal2 = LocalTime.now();
        Temporal temporal3 = LocalDateTime.now();
        Temporal temporal4 = ZonedDateTime.now();
        Temporal temporal5 = OffsetTime.now();
        Temporal temporal6 = OffsetDateTime.now();
        Temporal temporal7 = Year.now();
        Temporal temporal8 = YearMonth.now();
        Temporal temporal9 = Instant.now();
    }


    // Duration and Period
    @Test
    void createTemporalAmount() {
        Temporal temporal1 = LocalDate.of(2003, Month.JANUARY, 2);
        Temporal temporal2 = temporal1.minus(Period.ofYears(3)).plus(Period.ofDays(16));

        System.out.println(temporal1);
        System.out.println(temporal2);
    }

    @Test
    void createTemporalUnit() {
        long temporalUnit1 = ChronoUnit.YEARS.between(LocalDate.of(2003, Month.JANUARY, 2), LocalDate.now());

        System.out.println(temporalUnit1);

        Temporal temporal = LocalDate.of(2003, Month.JANUARY, 2);

        Temporal temporalUnit2 = temporal.minus(3, ChronoUnit.YEARS);
        System.out.println(temporalUnit2);
    }

    @Test
    void createTemporalField() {
        Temporal temporal = LocalDateTime.now();

        System.out.println(temporal.get(ChronoField.YEAR));
        System.out.println(temporal.get(ChronoField.MONTH_OF_YEAR));
        System.out.println(temporal.get(ChronoField.DAY_OF_YEAR));
        System.out.println(temporal.get(ChronoField.DAY_OF_MONTH));
        System.out.println(temporal.get(ChronoField.DAY_OF_WEEK));
        System.out.println(temporal.get(ChronoField.HOUR_OF_DAY));
        System.out.println(temporal.get(ChronoField.MINUTE_OF_HOUR));
        System.out.println(temporal.get(ChronoField.SECOND_OF_MINUTE));
        System.out.println(temporal.get(ChronoField.MILLI_OF_SECOND));
        System.out.println(temporal.get(ChronoField.NANO_OF_SECOND));

        // Jika ingin mendapatkan milis dari localdatetime yang tidak memiliki method getMilis()
        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println(localDateTime.get(ChronoField.MILLI_OF_SECOND));
    }

    @Test
    void createTemporalQuery() {
        Temporal temporal = LocalDateTime.now();

        var date = temporal.query(new TemporalQuery<List<Integer>>() {
            @Override
            public List<Integer> queryFrom(TemporalAccessor temporal) {
                List<Integer> list = new ArrayList<>();

                list.add(temporal.get(ChronoField.YEAR));
                list.add(temporal.get(ChronoField.MONTH_OF_YEAR));
                list.add(temporal.get(ChronoField.DAY_OF_MONTH));

                return list;
            }
        });

        System.out.println(date);
    }

    @Test
    void createTemporalAdjuster() {
        Temporal temporal1 = LocalDate.of(2003, Month.JANUARY, 2);
        System.out.println(temporal1);

        Temporal temporal2 = temporal1.with(new TemporalAdjuster() {
            @Override
            public Temporal adjustInto(Temporal temporal) {
                return LocalDate.of(
                        2000,
                        temporal.get(ChronoField.MONTH_OF_YEAR),
                        18
                );
            }
        });

        System.out.println(temporal2);

        Temporal temporal3 = temporal1.with(TemporalAdjusters.firstDayOfMonth());
        System.out.println(temporal3);

        Temporal temporal4 = temporal1.with(TemporalAdjusters.lastDayOfMonth());
        System.out.println(temporal4);

        Temporal temporal5 = temporal1.with(TemporalAdjusters.firstDayOfYear());
        System.out.println(temporal5);

        Temporal temporal6 = temporal1.with(TemporalAdjusters.lastDayOfYear());
        System.out.println(temporal6);
    }
}
