import java.util.List;
import java.util.stream.Stream;
public class ImmutableList {

    public static void main(String[] args)  {
        List<Integer> numbers = List.of(1, 2, 3);
        List<Integer> updatedNumbers = Stream.concat(
            numbers.stream(), Stream.of(4)).toList();
        System.out.println(numbers);
        System.out.println(updatedNumbers);
    }
}
