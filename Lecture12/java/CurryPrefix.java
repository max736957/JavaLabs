import java.util.function.Function;
public class CurryPrefix {

    public static void main(String[] args)  {
        Function<String, Function<String, String>> prefixer =
            prefix -> s -> prefix + ": " + s;
        Function<String, String> addUniversityPrefix = prefixer.apply("Університет");
        System.out.println(addUniversityPrefix.apply("Програмування"));
    }
}
