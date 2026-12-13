import java.lang.invoke.MethodHandles;
import java.nio.file.*;
public class HiddenClassDemo {
    public static void main(String[] args) throws Exception {
        var classData = Files.readAllBytes(Path.of("StudentClass.class"));
        var lookup = MethodHandles.lookup();
        var hiddenLookup = lookup.defineHiddenClass(classData, true);
        System.out.println(hiddenLookup.lookupClass().isHidden());
    }
}
