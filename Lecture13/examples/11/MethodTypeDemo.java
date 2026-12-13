import java.lang.invoke.*;
class MathOperations {
    public static int add(int a, int b) { return a + b; }
}
public class MethodTypeDemo {
    public static void main(String[] args) throws Throwable {
        MethodType methodType = MethodType.methodType(int.class, int.class, int.class);
        MethodHandle methodHandle = MethodHandles.lookup()
            .findStatic(MathOperations.class, "add", methodType);
        int result = (int) methodHandle.invokeExact(5, 10);
        System.out.println("Result: " + result);
        System.out.println("Descriptor: " + methodType.toMethodDescriptorString());
    }
}
