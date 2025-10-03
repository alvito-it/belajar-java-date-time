package alvitogamestore.datetime;

import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;

public class DayOfWeekTest {
    @Test
    void create() {
        DayOfWeek dayOfWeek1 = DayOfWeek.THURSDAY;
        DayOfWeek dayOfWeek2 = dayOfWeek1.plus(3);
        DayOfWeek dayOfWeek3 = dayOfWeek1.plus(8);
        DayOfWeek dayOfWeek4 = dayOfWeek1.minus(4);

        System.out.println(dayOfWeek1);
        System.out.println(dayOfWeek2);
        System.out.println(dayOfWeek3);
        System.out.println(dayOfWeek4);
    }
}
