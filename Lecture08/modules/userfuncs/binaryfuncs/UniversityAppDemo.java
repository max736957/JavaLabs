package binaryfuncs;
import java.util.ServiceLoader;
public class UniversityAppDemo {
    public static void main(String[] args) {
        ServiceLoader<ServiceProvider> loader = ServiceLoader.load(ServiceProvider.class);
        for (ServiceProvider sp : loader) {
            UniversityService service = sp.get();
            System.out.println(service.getName() + ": " + service.calculate(90, 75));
        }
    }
}
