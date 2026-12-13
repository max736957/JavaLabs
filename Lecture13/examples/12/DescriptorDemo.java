import java.lang.invoke.*;
public class DescriptorDemo {
    public String getInfo() { return "University Information"; }
    public static void main(String[] args) throws Throwable {
        MethodType methodType = MethodType.methodType(String.class);
        MethodHandle methodHandle = MethodHandles.lookup()
            .findVirtual(DescriptorDemo.class, "getInfo", methodType);
        DescriptorDemo demo = new DescriptorDemo();
        String info = (String) methodHandle.invokeExact(demo);
        System.out.println(info);
        System.out.println(methodType.toMethodDescriptorString());
    }
}
