import java.util.function.Function;
public class CapturedLocal {

    public static void main(String[] args)  {
        int i = 42;
        Function<String, String> f = s -> s + i;
        System.out.println(f.apply("Привіт, "));
    }
}
