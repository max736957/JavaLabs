import java.time.LocalDate;
import java.util.function.*;
public class PartialApplication {

    public static void main(String[] args)  {
        BiFunction<Integer, LocalDate, String> bif =
            (i, d) -> "Лічильник для " + d + ": " + i;
        Function<LocalDate, String> withCount = d -> bif.apply(42, d);
        LocalDate today = LocalDate.now();
        Function<Integer, String> forToday = i -> bif.apply(i, today);
        System.out.println(withCount.apply(today));
        System.out.println(forToday.apply(10));
    }
}
