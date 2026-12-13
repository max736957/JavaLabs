import java.util.function.Function;
public class HigherOrder {
    public static Function<String, String> makePrefixer(String prefix) {
        return s -> prefix + ": " + s;
    }
    public static String doubleApplier(String input, Function<String, String> f) {
        return f.apply(f.apply(input));
    }
    public static void main(String[] args)  {
        Function<String, String> f = makePrefixer("Університет");
        System.out.println(doubleApplier("Курс", f));
    }
}
