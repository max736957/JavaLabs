package university.reflection;
public class Main {
    public static void main(String[] args) {
        Module module = Main.class.getModule();
        System.out.println("Open module: " + module.getDescriptor().isOpen());
        System.out.println("Open package: " + module.isOpen("university.reflection"));
    }
}
