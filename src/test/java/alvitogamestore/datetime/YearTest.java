package alvitogamestore.datetime;

import org.junit.jupiter.api.Test;

import java.time.*;

public class YearTest {
    @Test
    void createYear() {
        Year year1 = Year.now();
        Year year2 = Year.of(2003);
        Year year3 = Year.parse("2018");

        System.out.println(year1);
        System.out.println(year2);
        System.out.println(year3);
    }

    @Test
    void createYearMonth() {
        YearMonth yearMonth1 = YearMonth.now();
        YearMonth yearMonth2 = YearMonth.of(2003, Month.JANUARY);
        YearMonth yearMonth3 = YearMonth.parse("2018-06");

        System.out.println(yearMonth1);
        System.out.println(yearMonth2);
        System.out.println(yearMonth3);
    }

    @Test
    void createMonthDay() {
        MonthDay monthDay1 = MonthDay.now();
        MonthDay monthDay2 = MonthDay.of(Month.JANUARY,2);
        MonthDay monthDay3 = MonthDay.parse("--06-10");

        System.out.println(monthDay1);
        System.out.println(monthDay2);
        System.out.println(monthDay3);
    }

    @Test
    void conversionToLocalDate() {
        Year year = Year.of(2003);
        YearMonth yearMonth = year.atMonth(Month.JANUARY);
        LocalDate localDate = yearMonth.atDay(2);
        System.out.println(localDate);

        LocalDateTime localDateTime = localDate.atTime(18, 30);
        System.out.println(localDateTime);

        MonthDay monthDay = MonthDay.from(localDateTime);
        System.out.println(monthDay);

        Year yearBack = Year.from(localDateTime);
        System.out.println(yearBack);
    }

    @Test
    void get() {
        Year year = Year.now();
        YearMonth yearMonth = YearMonth.now();
        MonthDay monthDay = MonthDay.now();

        System.out.println(year.getValue());
        System.out.println(yearMonth.getYear());
        System.out.println(yearMonth.getMonth());
        System.out.println(yearMonth.getMonthValue());
        System.out.println(monthDay.getMonth());
        System.out.println(monthDay.getMonthValue());
        System.out.println(monthDay.getDayOfMonth());
    }
}
