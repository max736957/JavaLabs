interface MyFunc {
    boolean func(int studentsInGroup);
}
public class CaptureDemo {
    public static void main(String[] args) {
        int maxStudents = 30;
        MyFunc checkGroupSize = studentsInGroup -> {
            return studentsInGroup <= maxStudents;
        };
        System.out.println(checkGroupSize.func(25));
        System.out.println(checkGroupSize.func(35));
    }
}
