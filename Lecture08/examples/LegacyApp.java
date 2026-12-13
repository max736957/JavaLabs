class Helper {
    public String getMessage() {
        return "Програма успішно запущена з використанням неіменованого модуля!";
    }
}
public class LegacyApp {
    public static void main(String[] args) {
        Helper helper = new Helper();
        System.out.println(helper.getMessage());
        System.out.println("Named: " + LegacyApp.class.getModule().isNamed());
    }
}
