public class GenericsDemo {
    static class Box<T> {
        private T value;
        Box(T value) { this.value = value; }
        T getValue() { return value; }
    }
    static <T> void print(T value) {
        System.out.println(value);
    }
    public static void main(String[] args) {
        Box<Integer> number = new Box<>(25);
        Box<String> text = new Box<>("Java");
        print(number.getValue());
        print(text.getValue());
    }
}
