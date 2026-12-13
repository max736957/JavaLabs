import java.util.function.*;
public class FunctionalInterfaces {
    public static void main(String[] args) {
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println(isEven.test(4));
        System.out.println(isEven.test(5));
        Consumer<String> print = System.out::println;
        Function<String, Integer> length = String::length;
        Supplier<String> supplier = () -> "Java";
        UnaryOperator<Integer> square = n -> n * n;
        BinaryOperator<Integer> add = (a, b) -> a + b;
        print.accept(supplier.get());
        print.accept("Довжина: " + length.apply("Java"));
        print.accept("Квадрат: " + square.apply(5));
        print.accept("Сума: " + add.apply(4, 6));
    }
}
