import java.util.List;
import java.util.concurrent.ForkJoinPool;
public class ParallelStreamDemo {
    record Musician(String name, String nationality) {
        String getName() { return name; }
        String getNationality() { return nationality; }
    }
    public static void main(String[] args) throws Exception {
        List<Musician> musicians = List.of(new Musician("The Beatles", "UK"),
            new Musician("Queen", "UK"), new Musician("The Doors", "USA"));
        List<String> origins2;
        try (var pool = new ForkJoinPool(4)) {
            origins2 = pool.submit(() -> musicians.parallelStream()
                .filter(a -> a.getName().startsWith("The"))
                .map(a -> a.getNationality()).toList()).get();
        }
        System.out.println(origins2);
    }
}
