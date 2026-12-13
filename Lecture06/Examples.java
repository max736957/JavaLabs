import java.io.*;
import java.sql.SQLException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

class GradeException {
    public static void main(String[] args) {
        int[] studentGrades = {90, 85, 75};
        try {
            int grade = studentGrades[5];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Помилка: некоректний індекс масиву.");
        }
    }
}

class ApplicationInput {
    public static void main(String[] args) {
        String input = args.length == 0 ? "abc" : args[0];
        try {
            int numberOfApplications = Integer.parseInt(input);
            System.out.println("Кількість заявок: " + numberOfApplications);
        } catch (NumberFormatException e) {
            System.out.println("Помилка: некоректний формат даних. Введіть число.");
        } catch (Exception e) {
            System.out.println("Невідома помилка: " + e.getMessage());
        }
    }
}

class UniversityProcessor {
    public static void main(String[] args) {
        int[] grades = new int[5];
        System.out.println("Перед генерацією винятку.");
        grades[8] = 95;  // Викликає ArrayIndexOutOfBoundsException
        System.out.println("Цей рядок не буде виконаний.");
    }
}

class StudentMarksProcessor {
    public static void main(String[] args) {
        int[] marks = { 50, 75, 100, 0, 85 };
        int[] totalMarks = { 10, 0, 25, 100, 5 };
        
        for (int i = 0; i < marks.length; i++) {
            try {
                System.out.println("Результат: " + marks[i] + " / " + totalMarks[i] + " = " + marks[i] / totalMarks[i]);
            } catch (ArithmeticException exc) {
                System.out.println("Ділення на нуль неможливо!");
            }
        }
    }
}

class UniversityReport {
    public static void main(String[] args) {
        int[] scores = { 10, 20, 30, 40, 50 };
        int[] divisors = { 2, 0, 5, 0, 10 };
        
        for (int i = 0; i < scores.length; i++) {
            try {
                System.out.println(scores[i] + " / " + divisors[i] + " = " + scores[i] / divisors[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Елемент не знайдено в масиві!");
            } catch (Throwable e) {
                System.out.println("Виникла помилка: " + e.getMessage());
            }
        }
    }
}

class ExamGrading {
    public static void main(String[] args) {
        int[] scores = { 10, 20, 30, 40, 50 };
        int[] divisors = { 2, 0, 5, 0, 10 };
        
        try {
            for (int i = 0; i < scores.length; i++) {
                try {
                    System.out.println(scores[i] + " / " + divisors[i] + " = " + scores[i] / divisors[i]);
                } catch (ArithmeticException e) {
                    System.out.println("Ділення на нуль неможливо!");
                }
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Елемент не знайдено в масиві! Програма завершена.");
        }
    }
}

class UniversityExam {
    public static void main(String[] args) {
        try {
            System.out.println("Перед оператором throw.");
            throw new ArithmeticException("Помилка в обчисленнях!");
        } catch (ArithmeticException exc) {
            System.out.println("Виняток перехоплено: " + exc.getMessage());
        }
        System.out.println("Після блоку try/catch.");
    }
}

class UniversityProcessing {
    public static void genException() {
        int[] scores = { 10, 20, 30, 40, 50 };
        int[] divisors = { 2, 0, 5, 0 };
        
        for (int i = 0; i < scores.length; i++) {
            try {
                System.out.println(scores[i] + " / " + divisors[i] + " = " + scores[i] / divisors[i]);
            } catch (ArithmeticException exc) {
                System.out.println("Ділення на нуль неможливо!");
            } catch (ArrayIndexOutOfBoundsException exc) {
                System.out.println("Елемент не знайдено в масиві!");
                throw exc; // Повторна генерація винятку
            }
        }
    }    
    public static void main(String[] args) {
        try {
            genException();
        } catch (ArrayIndexOutOfBoundsException exc) {
            System.out.println("Невиправна помилка - програма завершена.");
        }
    }
}

class StudentRecordSystem {
    public static void processStudentData() {
        int[] studentScores = new int[3];
        System.out.println("Перед обробкою даних студентів.");
        studentScores[5] = 95;  // Вихід за межі масиву
        System.out.println("Це повідомлення не буде відображене.");
    }

    public static void main(String[] args) {
        try {
            processStudentData();
        } catch (ArrayIndexOutOfBoundsException exc) {
            System.out.println("Стандартне повідомлення: ");
            System.out.println(exc.toString());
            System.out.println("\nТрасування стека: ");
            exc.printStackTrace();
        }
        System.out.println("Після обробки винятку.");
    }
}

class UseFinally {
    public static void main(String[] args) {
        try {
            throw new SQLException("Демонстраційна помилка");
        } catch (SQLException e) {
            System.out.println("Помилка при доступі до бази даних.");
        } finally {
            // Закриття з'єднання з базою даних
            System.out.println("З'єднання з базою даних закрито.");
        }
    }
}

class DatabaseManager {
    public static void main(String[] args) {
        try {
            connectToDatabase();
        } catch (SQLException e) {
            System.out.println("Помилка підключення до бази даних.");
        }
    }

    public static void connectToDatabase() throws SQLException {
        throw new SQLException("Демонстраційна помилка");
    }
}

class MultiCatchExample {
    public static void main(String[] args) {
        try {
            int result = 10 / 0; // Генерує ArithmeticException
            char[] chars = {'A', 'B', 'C'};
            System.out.println(chars[5]); // Генерує ArrayIndexOutOfBoundsException
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Перехоплено виключення: " + e);
        } finally {
            System.out.println("Завершення роботи програми.");
        }
    }
}

class NestedExceptionExample {
    public static void main(String[] args) {
        try {
            try {
                int result = 10 / 0;
            } catch (ArithmeticException e) {
                throw new RuntimeException("Помилка обчислення", e);
            }
        } catch (RuntimeException e) {
            System.out.println("Основна причина: " + e.getCause());
        }
    }
}

class NonIntResultException extends Exception {
    int n;
    int d;

    NonIntResultException(int i, int j) {
        n = i;
        d = j;
    }
    public String toString() {
        return "Результат " + n + " / " + d + " не є цілим числом.";
    }
}

class CustomExceptDemo {
    public static void main(String[] args) {
        int numer[] = { 4, 8, 15, 32, 64 };
        int denom[] = { 2, 0, 4, 4, 8 };        
        for (int i = 0; i < numer.length; i++) {
            try {
                if (denom[i] != 0 && numer[i] % denom[i] != 0)
                    throw new NonIntResultException(numer[i], denom[i]);                
                System.out.println(numer[i] + " / " + denom[i] + " = " + numer[i]/denom[i]);
            } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
                System.out.println("Виняток: " + e);
            } catch (NonIntResultException e) {
                System.out.println(e);
            }
        }
    }
}

class ReadBytes {
    public static void main(String[] args) throws IOException {
        byte[] data = new byte[10];
        
        System.out.println("Введіть кілька символів:");
        int count = System.in.read(data);  // Читання масиву байтів із клавіатури
        
        System.out.print("Ви ввели: ");
        for (int i = 0; i < count; i++) {
            System.out.print((char) data[i]);
        }
    }
}

class WriteDemo {
    public static void main(String[] args) {
        int b = 'X';  // Символ 'X'
        System.out.write(b);  // Запис байта
        System.out.write('\n');  // Новий рядок
    }
}

class FileCopyDemo {
    public static void main(String[] args) throws IOException {
        FileInputStream in = new FileInputStream("source.txt");
        FileOutputStream out = new FileOutputStream("destination.txt");

        int byteData;
        while ((byteData = in.read()) != -1) {
            out.write(byteData);  // Копіювання байтів із файлу
        }

        in.close();
        out.close();
    }
}

class ShowFile {
    public static void main(String args[]) {
        int i;
        FileInputStream fin = null;

        if(args.length != 1) {
            System.out.println("Використання: ShowFile ім'я-файлу");
            return;
        }
        try {
            fin = new FileInputStream(args[0]);
            do {
                i = fin.read();
                if(i != -1) System.out.print((char) i);
            } while(i != -1);
        } catch(FileNotFoundException exc) {
            System.out.println("Файл не знайдено.");
        } catch(IOException exc) {
            System.out.println("Помилка при читанні файлу.");
        } finally {
            try {
                if(fin != null) fin.close();
            } catch(IOException exc) {
                System.out.println("Помилка при закритті файлу.");
            }
        }
    }
}

class CopyFile {
    public static void main(String args[]) throws IOException {
        FileInputStream fin = null;
        FileOutputStream fout = null;

        if (args.length != 2) {
            System.out.println("Використання: CopyFile ім'я-джерело ім'я-ціль");
            return;
        }

        try {
            fin = new FileInputStream(args[0]);
            fout = new FileOutputStream(args[1]);
            int i;
            while ((i = fin.read()) != -1) {
                fout.write(i);
            }
        } catch (IOException exc) {
            System.out.println("Помилка введення-виведення: " + exc);
        } finally {
            if (fin != null) fin.close();
            if (fout != null) fout.close();
        }
    }
}

class ReadChars {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in, StandardCharsets.UTF_8));
        int c;
        System.out.println("Вводите символи; для виходу введіть крапку.");
        do {
            c = br.read();
            if (c != -1) System.out.println((char) c);
        } while (c != '.' && c != -1);
    }
}

class ReadLines {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in, StandardCharsets.UTF_8));
        String str;
        System.out.println("Вводите строки текста.");
        System.out.println("Для завершення введіть 'stop'.");
        do {
            str = br.readLine();
            System.out.println(str);
        } while (str != null && !str.equals("stop"));
    }
}

class PrintWriterDemo {
    public static void main(String[] args) {
        PrintWriter pw = new PrintWriter(System.out, true);
        int i = 10;
        double d = 123.65;
        
        pw.println("Використання PrintWriter.");
        pw.println(i);
        pw.println(d);
        pw.println(i + " + " + d + " дорівнює " + (i + d));
    }
}

class StudentInfoSaver {
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        try (FileWriter fw = new FileWriter("students.txt", true)) {
            String input;
            do {
                System.out.print("Введіть ім'я студента (stop для завершення): ");
                input = reader.readLine();
                if (!input.equalsIgnoreCase("stop")) {
                    fw.write(input + "\n");  // записати ім'я студента у файл
                }
            } while (!input.equalsIgnoreCase("stop"));
        } catch (IOException e) {
            System.out.println("Помилка запису: " + e.getMessage());
        }
    }
}

class StudentInfoReader {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);  // вивести рядок з файлу
            }
        } catch (IOException e) {
            System.out.println("Помилка читання: " + e.getMessage());
        }
    }
}

class AvgNums {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str;
        int n;
        double sum = 0.0, avg, t;
        System.out.print("Скільки чисел ви будете вводити: ");
        str = br.readLine();
        try {
            n = Integer.parseInt(str);  // перетворити рядок у ціле число
        } catch (NumberFormatException exc) {
            System.out.println("Недопустимий формат.");
            return;
        }
        System.out.println("Введіть " + n + " чисел.");
        for (int i = 0; i < n; i++) {
            str = br.readLine();
            try {
                t = Double.parseDouble(str);  // перетворити рядок у число з плаваючою комою
            } catch (NumberFormatException exc) {
                System.out.println("Недопустимий формат.");
                t = 0.0;
            }
            sum += t;
        }
        avg = sum / n;
        System.out.println("Середнє значення: " + avg);
    }
}

class ScannerExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть ціле число: ");
        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();  // зчитати ціле число
            System.out.println("Ви ввели: " + number);
        } else {
            System.out.println("Введене значення не є цілим числом.");
        }
    }
}

class TryWithResources {
    public static void main(String[] args) {
        try (FileInputStream fin = new FileInputStream("myfile.txt")) {
            int i;
            while ((i = fin.read()) != -1) {
                System.out.print((char) i);
            }
        } catch (IOException exc) {
            System.out.println("Помилка введення-виведення: " + exc);
        }
    }
}

class DataStreamDemo {
    public static void main(String[] args) throws IOException {
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream("data.bin"))) {
            out.writeInt(25);
            out.writeDouble(12.5);
            out.writeBoolean(true);
        }
        try (DataInputStream in = new DataInputStream(new FileInputStream("data.bin"))) {
            System.out.println("int: " + in.readInt());
            System.out.println("double: " + in.readDouble());
            System.out.println("boolean: " + in.readBoolean());
        }
    }
}

class RandomAccessDemo {
    public static void main(String[] args) throws IOException {
        try (RandomAccessFile file = new RandomAccessFile("numbers.bin", "rw")) {
            file.setLength(0);
            file.writeInt(10);
            file.writeInt(20);
            file.writeInt(30);
            file.seek(4);
            System.out.println("Друге число: " + file.readInt());
            file.seek(4);
            file.writeInt(99);
            file.seek(0);
            while (file.getFilePointer() < file.length()) {
                System.out.println(file.readInt());
            }
        }
    }
}

class ExceptionHierarchy {
    public static void main(String[] args) {
        Class<?> type = ArithmeticException.class;
        while (type != null) {
            System.out.println(type.getSimpleName());
            type = type.getSuperclass();
        }
        try {
            throw new IOException("Перевірений виняток");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

class CharacterStreams {
    public static void main(String[] args) throws IOException {
        StringWriter writer = new StringWriter();
        try (BufferedWriter bw = new BufferedWriter(writer)) {
            bw.write("Привіт, Java!");
        }
        try (StringReader reader = new StringReader(writer.toString())) {
            int c;
            while ((c = reader.read()) != -1) System.out.print((char) c);
            System.out.println();
        }
    }
}

class StandardStreams {
    public static void main(String[] args) throws IOException {
        System.out.println("Введіть символ:");
        int c = System.in.read();
        if (c != -1) System.out.println("Символ: " + (char) c);
        System.err.println("Приклад System.err");
    }
}
