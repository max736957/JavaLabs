public class IdentityDemo {
    public static void main(String[] args) {
        Object a = new Object();
        Object b = new Object();
        System.out.println(a == b);
        Object same = a;
        System.out.println(a == same);
    }
}
