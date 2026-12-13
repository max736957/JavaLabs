import java.util.concurrent.Callable;
import java.util.function.Supplier;
public class PureFunctions {

    public static void main(String[] args) throws Exception {
        Callable<Integer> calculation = () -> 20 + 22;
        Supplier<Integer> supplier = () -> 6 * 7;
        System.out.println("Callable: " + calculation.call());
        System.out.println("Supplier: " + supplier.get());
    }
}
