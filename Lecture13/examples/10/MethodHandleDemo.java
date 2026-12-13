import java.lang.invoke.*;
class Library {
    public String getBookTitle(String bookCode) { return "Title for " + bookCode; }
}
public class MethodHandleDemo {
    public static void main(String[] args) throws Throwable {
        Library library = new Library();
        MethodType methodType = MethodType.methodType(String.class, String.class);
        MethodHandle methodHandle = MethodHandles.lookup()
            .findVirtual(Library.class, "getBookTitle", methodType);
        String title = (String) methodHandle.invokeExact(library, "JAVA101");
        System.out.println(title);
    }
}
