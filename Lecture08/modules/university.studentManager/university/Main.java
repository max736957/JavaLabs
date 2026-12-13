package university;
import university.courses.Course;
import university.database.Database;
public class Main {
    public static void main(String[] args) {
        System.out.println("Курс: " + Course.getName());
        System.out.println(Database.status());
        System.out.println("java.base: " + Object.class.getModule().getName());
        System.out.println("Модуль dataManager завантажено: " +
                ModuleLayer.boot().findModule("university.dataManager").isPresent());
    }
}
