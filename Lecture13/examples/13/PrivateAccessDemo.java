import java.lang.invoke.*;
public class PrivateAccessDemo {
    private void privateMethod() { System.out.println("Accessed private method!"); }
    public static void main(String[] args) throws Throwable {
        PrivateAccessDemo demo = new PrivateAccessDemo();
        MethodType methodType = MethodType.methodType(void.class);
        MethodHandle methodHandle = MethodHandles.lookup()
            .findSpecial(PrivateAccessDemo.class, "privateMethod", methodType,
                         PrivateAccessDemo.class);
        methodHandle.invokeExact(demo);
    }
}
