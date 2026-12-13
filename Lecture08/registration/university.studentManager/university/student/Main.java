package university.student;
import java.util.ServiceLoader;
import university.registration.CourseProvider;
public class Main {
    public static void main(String[] args) {
        for (CourseProvider provider : ServiceLoader.load(CourseProvider.class)) {
            System.out.println(provider.register());
        }
    }
}
