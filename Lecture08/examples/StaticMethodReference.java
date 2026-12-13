import java.util.function.IntPredicate;
class StudentUtils {
    public static boolean isPassingGrade(int grade) {
        return grade >= 60;
    }
}
public class StaticMethodReference {
    public static void main(String[] args) {
        IntPredicate passingPredicate = StudentUtils::isPassingGrade;
        System.out.println(passingPredicate.test(85));
        System.out.println(passingPredicate.test(55));
    }
}
