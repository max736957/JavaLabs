import java.util.stream.Stream;
public class LazyOperations {

    public static void main(String[] args)  {
        Stream<Integer> numbers = Stream.of(1, 2, 3, 4, 5)
            .filter(n -> n > 2)
            .map(n -> n * 2);
        numbers.forEach(System.out::println);
    }
}
