public class ThreadBuilderDemo {
    public static Thread makeThread(Runnable r) {
        return Thread.ofVirtual().unstarted(r);
    }
    public static void main(String[] args) throws InterruptedException {
        Thread thread = makeThread(() -> System.out.println("Task completed"));
        System.out.println("Before start: " + thread.getState());
        thread.start();
        thread.join();
        System.out.println("Virtual: " + thread.isVirtual());
    }
}
