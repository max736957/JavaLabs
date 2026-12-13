public class LoomDemo {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> System.out.println("Віртуальний потік");
        Thread thread = Thread.startVirtualThread(task);
        thread.join();
        System.out.println("Virtual: " + thread.isVirtual());
    }
}
