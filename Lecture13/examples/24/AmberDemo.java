public class AmberDemo {
    public static void main(String[] args) {
        String status = "enrolled";
        var student = switch (status) {
            case "enrolled" -> "Студент записаний";
            case "graduated" -> "Студент випустився";
            default -> "Невідомий статус студента";
        };
        System.out.println(student);
    }
}
