import java.util.List;
public class BoundedGenerics {
    static <T extends Number> double sum(List<T> numbers) {
        double result = 0;
        for (T number : numbers) result += number.doubleValue();
        return result;
    }
    static void print(List<?> values) {
        for (Object value : values) System.out.println(value);
    }
    public static void main(String[] args) {
        System.out.println(sum(List.of(1, 2, 3)));
        System.out.println(sum(List.of(2.5, 3.5)));
        print(List.of("Java", 17));
    }
}
