import java.util.List;
public class LazyStream {

    public static void main(String[] args)  {
        var result = List.of(1, 2, 3, 4)
            .stream()
            .map(it -> it * 2)
            .filter(it -> it > 4)
            .toList();
        System.out.println(result);
    }
}
