import java.util.*;
import java.util.stream.Collectors;

public class LambdaExample {
    record Student(String name, int grade) {
        String getName() { return name; }
        int getGrade() { return grade; }
    }
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Ivan", 85));
        students.add(new Student("Olga", 92));
        students.add(new Student("Petro", 88));
        students.add(new Student("Maria", 95));
        List<Student> topStudents = students.stream()
                .filter(student -> student.getGrade() >= 90)
                .collect(Collectors.toList());
        System.out.println("Студенти з оцінками >= 90:");
        topStudents.forEach(student -> System.out.println(student.getName()));
    }
}
