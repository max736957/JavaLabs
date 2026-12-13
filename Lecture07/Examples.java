import static java.lang.Math.sqrt;
import static java.lang.Math.pow;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CountDownLatch;

class StudentThread extends Thread {
    public void run() {
        System.out.println("Обробка запиту...");
    }
    public static void main(String[] args) throws InterruptedException {
        StudentThread thread = new StudentThread();
        thread.start();
        thread.join();
    }
}

class Task implements Runnable {
    public void run() {
        System.out.println("Запуск нового потоку");
    }
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(new Task());
        thread.start();
        thread.join();
    }
}

class NamedThread {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(new Task(), "StudentThread");
        thread.start();
        System.out.println("Ім'я потоку: " + thread.getName());
        thread.join();
    }
}

class MyThread implements Runnable {
    Thread t;
    String threadName;
    MyThread(String name) {
        threadName = name;
        t = new Thread(this, name);
        System.out.println("Потік " + threadName + " створено.");
    }
    public static MyThread createAndStart(String name) {
        MyThread myThread = new MyThread(name);
        myThread.t.start();
        return myThread;
    }
    @Override
    public void run() {
        System.out.println("Потік " + threadName + " запущено.");
        try {
            for (int count = 0; count < 10; count++) {
                Thread.sleep(400);
                System.out.println(threadName + ": count = " + count);
            }
        } catch (InterruptedException exc) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Потік " + threadName + " завершено.");
    }
}

class FactoryExample {
    public static void main(String[] args) throws InterruptedException {
        MyThread mt = MyThread.createAndStart("StudentThread");
        mt.t.join();
    }
}

class ThreeThreads {
    public static void main(String[] args) {
        MyThread mt1 = MyThread.createAndStart("Thread #1");
        MyThread mt2 = MyThread.createAndStart("Thread #2");
        MyThread mt3 = MyThread.createAndStart("Thread #3");
    }
}

class MoreThreads {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Запуск потоків.");
        MyThread mt1 = MyThread.createAndStart("Child #1");
        MyThread mt2 = MyThread.createAndStart("Child #2");
        MyThread mt3 = MyThread.createAndStart("Child #3");
        mt1.t.join();
        mt2.t.join();
        mt3.t.join();
        System.out.println("Головний потік завершено.");
    }
}

class CheckThreadStatus {
    public static void main(String[] args) throws InterruptedException {
        MyThread mt1 = MyThread.createAndStart("Task #1");
        MyThread mt2 = MyThread.createAndStart("Task #2");
        MyThread mt3 = MyThread.createAndStart("Task #3");
        do {
            System.out.print(".");
            Thread.sleep(100);
        } while (mt1.t.isAlive() || mt2.t.isAlive() || mt3.t.isAlive());
        System.out.println("\nГоловний потік завершений.");
    }
}

class JoinExample {
    public static void main(String[] args) throws InterruptedException {
        MyThread mt1 = MyThread.createAndStart("Task #1");
        MyThread mt2 = MyThread.createAndStart("Task #2");
        MyThread mt3 = MyThread.createAndStart("Task #3");
        mt1.t.join();
        System.out.println("Task #1 приєднано.");
        mt2.t.join();
        System.out.println("Task #2 приєднано.");
        mt3.t.join();
        System.out.println("Task #3 приєднано.");
        System.out.println("Головний потік завершений.");
    }
}

class Priority implements Runnable {
    Thread thrd;
    Priority(String name) {
        thrd = new Thread(this, name);
    }
    public void run() {
        System.out.println(thrd.getName() + ": " + thrd.getPriority());
    }
    public static void main(String[] args) throws InterruptedException {
        Priority mt1 = new Priority("Високий пріоритет");
        Priority mt2 = new Priority("Низький пріоритет");
        mt1.thrd.setPriority(Thread.NORM_PRIORITY + 2);
        mt2.thrd.setPriority(Thread.NORM_PRIORITY - 2);
        mt1.thrd.start();
        mt2.thrd.start();
        mt1.thrd.join();
        mt2.thrd.join();
    }
}

class SyncTask {
    private int count = 0;
    public synchronized void increment() { count++; }
    public int getCount() { return count; }
    static class CounterThread extends Thread {
        SyncTask task;
        CounterThread(SyncTask task) { this.task = task; }
        public void run() {
            for (int i = 0; i < 1000; i++) task.increment();
        }
    }
    public static void main(String[] args) throws InterruptedException {
        SyncTask task = new SyncTask();
        CounterThread t1 = new CounterThread(task);
        CounterThread t2 = new CounterThread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Значення лічильника: " + task.getCount());
    }
}

class SharedResource {
    private int value;
    synchronized int updateResource(int[] nums) {
        value = 0;
        for (int num : nums) {
            value += num;
            System.out.println(Thread.currentThread().getName() + " = " + value);
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        return value;
    }
    public static void main(String[] args) throws InterruptedException {
        SharedResource resource = new SharedResource();
        Thread t1 = new Thread(() -> resource.updateResource(new int[]{1, 2, 3}), "A");
        Thread t2 = new Thread(() -> resource.updateResource(new int[]{4, 5, 6}), "B");
        t1.start(); t2.start(); t1.join(); t2.join();
    }
}

class Library {
    private int books;
    Library(int totalBooks) { books = totalBooks; }
    void borrowBook(String student) {
        synchronized (this) {
            if (books > 0) {
                System.out.println(student + " взяв книгу.");
                books--;
            } else {
                System.out.println("Немає книг для " + student);
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Library library = new Library(1);
        Thread t1 = new Thread(() -> library.borrowBook("Іван"));
        Thread t2 = new Thread(() -> library.borrowBook("Олена"));
        t1.start(); t2.start(); t1.join(); t2.join();
    }
}

class Printer {
    private boolean isBusy = false;
    void printDocument(String docName) {
        synchronized (this) {
            while (isBusy) {
                try {
                    System.out.println("Очікування: " + docName);
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            isBusy = true;
        }
        try {
            System.out.println("Друк документу: " + docName);
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            synchronized (this) {
                isBusy = false;
                notifyAll();
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Printer printer = new Printer();
        Thread t1 = new Thread(() -> printer.printDocument("Report"));
        Thread t2 = new Thread(() -> printer.printDocument("Notes"));
        t1.start(); t2.start(); t1.join(); t2.join();
    }
}

class PauseResumeDemo implements Runnable {
    private boolean suspended = false;
    private boolean stopped = false;
    private final CountDownLatch started = new CountDownLatch(1);
    public synchronized void mysuspend() { suspended = true; }
    public synchronized void myresume() { suspended = false; notify(); }
    public synchronized void mystop() { stopped = true; notifyAll(); }
    @Override
    public void run() {
        try {
            for (int i = 1; i < 100; i++) {
                synchronized (this) {
                    while (suspended && !stopped) wait();
                    if (stopped) break;
                    System.out.println(i);
                    started.countDown();
                }
                Thread.sleep(250);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Потік завершено.");
    }
    public static void main(String[] args) throws InterruptedException {
        PauseResumeDemo task = new PauseResumeDemo();
        Thread thread = new Thread(task);
        thread.start();
        task.started.await();
        Thread.sleep(300);
        task.mysuspend();
        System.out.println("Пауза");
        Thread.sleep(500);
        task.myresume();
        System.out.println("Відновлення");
        Thread.sleep(500);
        task.mystop();
        thread.join();
    }
}

class EnumExample {
    enum Course { MATHEMATICS, PHYSICS, PROGRAMMING, CHEMISTRY }
    public static void main(String[] args) {
        Course myCourse = Course.PROGRAMMING;
        System.out.println("My selected course is: " + myCourse);
    }
}

class EnumSwitch {
    enum Subject { MATHEMATICS, PHYSICS, PROGRAMMING, CHEMISTRY }
    public static void main(String[] args) {
        Subject currentSubject = Subject.MATHEMATICS;
        switch (currentSubject) {
            case MATHEMATICS: System.out.println("Math lesson in progress."); break;
            case PHYSICS: System.out.println("Physics lesson in progress."); break;
            case PROGRAMMING: System.out.println("PROGRAMMING lesson in progress."); break;
            case CHEMISTRY: System.out.println("CHEMISTRY lesson in progress."); break;
        }
    }
}

class EnumValues {
    enum Subject { MATHEMATICS, PHYSICS, LITERATURE, HISTORY }
    public static void main(String[] args) {
        System.out.println("Усі предмети:");
        for (Subject s : Subject.values()) System.out.println(s);
        Subject specificSubject = Subject.valueOf("PHYSICS");
        System.out.println("Вибраний предмет: " + specificSubject);
    }
}

class EnumConstructor {
    enum Subject {
        MATHEMATICS(5), PHYSICS(4), LITERATURE(3), HISTORY(2);
        private int complexity;
        Subject(int complexity) { this.complexity = complexity; }
        public int getComplexity() { return complexity; }
    }
    public static void main(String[] args) {
        for (Subject subject : Subject.values()) {
            System.out.println(subject + " has complexity level: " + subject.getComplexity());
        }
    }
}

class EnumCompare {
    enum Subject { MATHEMATICS, PHYSICS, LITERATURE, HISTORY }
    public static void main(String[] args) {
        for (Subject subject : Subject.values()) {
            System.out.println(subject + " " + subject.ordinal());
        }
        Subject subject1 = Subject.MATHEMATICS;
        Subject subject2 = Subject.PHYSICS;
        if (subject1.compareTo(subject2) < 0) {
            System.out.println(subject1 + " перед " + subject2);
        } else if (subject1.compareTo(subject2) > 0) {
            System.out.println(subject1 + " після " + subject2);
        } else {
            System.out.println(subject1 + " дорівнює " + subject2);
        }
    }
}

class CharacterBoxing {
    public static void main(String[] args) {
        Character studentGrade = 'A';
        char gradeLetter = studentGrade;
        System.out.println(gradeLetter);
    }
}

class WrapperExample {
    public static void main(String[] args) {
        Integer studentScore = 85;
        int finalScore = studentScore + 5;
        System.out.println("Остаточний бал студента: " + finalScore);
    }
}

class AutoboxExample {
    public static void main(String[] args) {
        Integer studentID = 123456;
        int processedID = studentID + 100;
        System.out.println("Студентський номер після обробки: " + processedID);
    }
}

class MethodBoxing {
    static void processStudentID(Integer id) {
        System.out.println("Оброблено студентський ID: " + id);
    }
    static int getBonusPoints() { return 5; }
    static Integer calculateFinalGrade() { return 95; }
    public static void main(String[] args) {
        processStudentID(12345);
        int bonus = getBonusPoints();
        System.out.println("Бонусні бали: " + bonus);
        int finalGrade = calculateFinalGrade();
        System.out.println("Остаточна оцінка студента: " + finalGrade);
    }
}

class ExpressionExample {
    public static void main(String[] args) {
        Integer coursePoints = 90;
        int bonus = 10;
        coursePoints += bonus;
        System.out.println("Загальна кількість балів курсу: " + coursePoints);
    }
}

class BoxingSwitch {
    public static void main(String[] args) {
        Integer gradeLevel = 3;
        switch (gradeLevel) {
            case 1: System.out.println("Перший курс"); break;
            case 2: System.out.println("Другий курс"); break;
            case 3: System.out.println("Третій курс"); break;
            default: System.out.println("Курс не визначено");
        }
    }
}

class BoxingEfficiency {
    public static void main(String[] args) {
        Double mathA = 85.7, mathB = 92.5, mathC = 88.3;
        Double averageGrade = (mathA + mathB + mathC) / 3;
        double finalGrade = (85.7 + 92.5 + 88.3) / 3;
        System.out.println("Double: " + averageGrade);
        System.out.println("Середній бал курсу: " + finalGrade);
    }
}

class QuadraticEquation {
    public static void main(String[] args) {
        double a = 1, b = -3, c = 2;
        double discriminant = pow(b, 2) - 4 * a * c;
        double x1 = (-b + sqrt(discriminant)) / (2 * a);
        double x2 = (-b - sqrt(discriminant)) / (2 * a);
        System.out.println("Корені рівняння: x1 = " + x1 + ", x2 = " + x2);
    }
}

class AnnotationExample {
    @Retention(RetentionPolicy.RUNTIME)
    @interface CourseInfo {
        String courseName();
        int year();
    }
    @CourseInfo(courseName = "Java Programming", year = 2024)
    static class UniversityCourse {
        @Override
        public String toString() { return "UniversityCourse"; }
    }
    @Deprecated
    static class OldCourse {
        @Deprecated
        public String getCourseName() { return "Old Java Course"; }
    }
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        CourseInfo info = UniversityCourse.class.getAnnotation(CourseInfo.class);
        System.out.println(info.courseName() + ", " + info.year());
        System.out.println(new UniversityCourse());
        System.out.println(new OldCourse().getCourseName());
    }
}

class InstanceOfExample {
    static class Course { }
    static class OnlineCourse extends Course { }
    public static void main(String[] args) {
        Course course = new OnlineCourse();
        if (course instanceof OnlineCourse) {
            System.out.println("Це онлайн-курс.");
        } else {
            System.out.println("Це не онлайн-курс.");
        }
    }
}
