class Course {
    public final void startCourse() { System.out.println("Course has started."); }
}
class ProgrammingCourse extends Course { }
public class UniversityApp {
    public static void main(String[] args) {
        Course course = new ProgrammingCourse();
        course.startCourse();
    }
}
