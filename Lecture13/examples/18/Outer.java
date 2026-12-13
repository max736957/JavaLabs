public class Outer {
    private int i = 0;
    public class Inner {
        public int getI() { return i; }
    }
    public static void main(String[] args) {
        Outer outer = new Outer();
        Inner inner = outer.new Inner();
        System.out.println(inner.getI());
        System.out.println(Inner.class.getNestHost().getSimpleName());
    }
}
