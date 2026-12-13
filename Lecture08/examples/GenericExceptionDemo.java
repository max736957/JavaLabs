import java.io.IOException;
public class GenericExceptionDemo {
    interface Action<E extends Exception> {
        void run() throws E;
    }
    static <E extends Exception> void execute(Action<E> action) throws E {
        action.run();
    }
    public static void main(String[] args) {
        try {
            execute(() -> { throw new IOException("Помилка читання"); });
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
