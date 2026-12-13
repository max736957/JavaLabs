import java.util.*;
public class GenericRestrictions {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        List<String> words = new ArrayList<>();
        words.add("Java");
        System.out.println(numbers);
        System.out.println(words);
        System.out.println("Однаковий runtime-клас: " +
                (numbers.getClass() == words.getClass()));
    }
}
