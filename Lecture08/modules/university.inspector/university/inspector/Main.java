package university.inspector;
import java.lang.reflect.Field;
public class Main {
    public static void main(String[] args) throws Exception {
        Class<?> type = Class.forName("university.student.records.Student");
        Object student = type.getConstructor().newInstance();
        Field name = type.getDeclaredField("name");
        name.setAccessible(true);
        System.out.println("Ім'я: " + name.get(student));
    }
}
