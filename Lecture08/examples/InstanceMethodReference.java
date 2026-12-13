import java.util.function.IntPredicate;
public class InstanceMethodReference {
    static class Student {
        private String name;
        Student(String name) { this.name = name; }
        boolean hasPassed(int grade) { return grade >= 60; }
    }
    public static void main(String[] args) {
        Student john = new Student("John");
        IntPredicate passCheck = john::hasPassed;
        System.out.println(passCheck.test(65));
        System.out.println(passCheck.test(55));
    }
}
