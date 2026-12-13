import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

class CreditStatus {
    public static void main(String[] args) {
        int credits = 30;
        String status;

        switch (credits) {
            case 30 -> status = "Відмінник";
            case 20 -> status = "Добре";
            case 10 -> status = "Задовільно";
            default -> status = "Потребує додаткового навчання";
        }

        System.out.println("Статус студента: " + status);
    }
}

class ExamCategory {
    public static void main(String[] args) {
        int examScore = 85;
        String category;

        switch (examScore) {
            case 90, 85, 80 -> category = "Відмінник";
            case 75, 70 -> category = "Добре";
            case 60, 65 -> category = "Задовільно";
            default -> category = "Не склав";
        }

        System.out.println("Категорія студента: " + category);
    }
}

class YieldDemo {
    public static void main(String[] args) {
        String subjectType = "практика";
        String assessmentType = switch (subjectType) {
            case "лекція", "семінар" -> { yield "тест"; }
            case "практика", "лабораторна" -> { yield "лабораторна робота"; }
            case "курсовий проект" -> { yield "іспит"; }
            default -> { yield "інше"; }
        };

        System.out.println("Тип оцінювання для дисципліни: " + assessmentType);
    }
}

class ArrowSwitch {
    public static void main(String[] args) {
        String activityType = "лабораторна";
        String assessmentType = switch (activityType) {
            case "лекція", "семінар" -> "тестування";
            case "практика", "лабораторна" -> "лабораторна робота";
            case "курсовий проект" -> "іспит";
            default -> "інше";
        };

        System.out.println("Тип оцінювання: " + assessmentType);
    }
}

class CourseCategory {
    public static void main(String[] args) {
        String courseType = "практика";
        boolean extraResources;
        String category = switch (courseType) {
            case "лекція", "семінар" -> {
                extraResources = false;
                yield "Теоретичний курс";
            }
            case "практика", "лабораторна" -> {
                extraResources = true;
                yield "Практичний курс";
            }
            case "курсовий проект" -> {
                extraResources = true;
                yield "Проектний курс";
            }
            default -> {
                extraResources = false;
                yield "Інше";
            }
        };

        System.out.println("Категорія курсу: " + category);
        if (extraResources) {
            System.out.println("Необхідна плата за додаткові ресурси.");
        }
    }
}

class ErrorSwitch {
    public static String getErrorMessage() {
        return "Помилка: неправильні дані.";
    }

    public static void main(String[] args) {
        int errorCode = -1;
        boolean normalCompletion = false;
        String message = switch (errorCode) {
            case -1 -> getErrorMessage();  // Виклик методу для отримання повідомлення про помилку
            case 0 -> {
                normalCompletion = true;
                yield "Завершено без помилок";
            }
            case 1 -> "Попередження: необхідна перевірка";
            default -> "Невідомий стан";
        };

        System.out.println("Повідомлення: " + message);
        if (normalCompletion) {
            System.out.println("Процес завершився успішно.");
        }
    }
}

class StudentFacultyDemo {
    enum Faculty { Engineering, Law, Medicine, Arts, Other }
    enum StudyType { FullTime, PartTime }

    public static void main(String[] args) {
        String[] students = {
            "Іван Іваненко", "Ольга Петрів", "Сергій Ковальчук", "Марія Шевченко",
            "Андрій Олійник", "Галина Гончар", "Тарас Довженко", "Микола Вернигора",
            "Людмила Сокіл", "Ірина Кравець", "Павло Сидоренко", "Катерина Яремчук", "Іван Коваленко"
        };

        for (String student : students) {
            Faculty faculty = switch (student) {
                case "Іван Іваненко", "Ольга Петрів", "Сергій Ковальчук" -> Faculty.Engineering;
                case "Марія Шевченко", "Андрій Олійник", "Галина Гончар" -> Faculty.Law;
                case "Тарас Довженко", "Микола Вернигора" -> Faculty.Medicine;
                case "Людмила Сокіл", "Ірина Кравець", "Павло Сидоренко", "Катерина Яремчук" -> Faculty.Arts;
                default -> Faculty.Other;
            };
            StudyType studyType = switch (student) {
                case "Іван Коваленко", "Тарас Довженко" -> StudyType.PartTime;
                default -> StudyType.FullTime;
            };
            if (faculty == Faculty.Other)
                System.out.println(student + " не належить до відомого факультету");
            else
                System.out.println(student + " належить до факультету " + faculty + " (" + studyType + ")");
        }
    }
}

record Student(String name, int id, double averageGrade) {}

class UniversityRecord {
    public static void main(String[] args) {
        Student student = new Student("Олексій", 12345, 90.5);
        System.out.println("Ім'я: " + student.name());
        System.out.println("Номер: " + student.id());
        System.out.println("Середній бал: " + student.averageGrade());
    }
}

record ValidatedStudent(String name, int id, double averageGrade) {
    public ValidatedStudent {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Ім'я не може бути пустим");
        }
        if (!Double.isFinite(averageGrade) || averageGrade < 0 || averageGrade > 100) {
            throw new IllegalArgumentException("Бал має бути між 0 і 100");
        }
    }
}

class RecordValidation {
    public static void main(String[] args) {
        ValidatedStudent student = new ValidatedStudent("Олексій", 12345, 90.5);
        System.out.println("Ім'я: " + student.name());
        try {
            new ValidatedStudent("", 12345, 90.5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

record StudentRecord(String name, int studentID, double gpa) {
    public StudentRecord(String name, int studentID, String gpa) {
        this(name, studentID, Double.parseDouble(gpa));
    }
}

class StudentRecordDemo {
    public static void main(String[] args) {
        StudentRecord student = new StudentRecord("Олексій", 12345, "90.5");
        System.out.println(student);
    }
}

record CourseRecord(String courseName, int courseId, double creditHours) {
    public CourseRecord {
        if (courseName.isEmpty()) {
            throw new IllegalArgumentException("Назва курсу не може бути порожньою.");
        }
    }
    public CourseRecord(String courseName, int courseId, String creditHours) {
        this(courseName, courseId, Double.parseDouble(creditHours));
    }
}

class CourseRecordDemo {
    public static void main(String[] args) {
        CourseRecord course = new CourseRecord("Java", 101, "30.0");
        System.out.println(course);
        try {
            new CourseRecord("", 102, 20.0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

record StudentGrade(String name, double grade) {
    public double getDiscountedGrade(double percentage) {
        return grade - (grade * percentage / 100.0);
    }
}

class StudentGradeDemo {
    public static void main(String[] args) {
        StudentGrade student = new StudentGrade("Іван", 90);
        System.out.println("Оцінка: " + student.grade());
        System.out.println("Зі знижкою 10%: " + student.getDiscountedGrade(10));
    }
}

class InstanceOfPattern {
    record Student(String name, int id, double averageGrade) {}

    public static void main(String[] args) {
        Object obj = new Student("Іван", 12345, 90.5);
        if (obj instanceof Student s) {
            System.out.println("Студент: " + s.name());
        }
    }
}

class InstanceOfCondition {
    public static void main(String[] args) {
        Object obj = 5;
        if (obj instanceof Integer i && (i > 0 && i < 10)) {
            System.out.println("Це ціле число між 1 і 10: " + i);
        }
    }
}

class SealedClassDemo {
    static sealed class Course permits Math, Physics {
        // Код класу
    }

    static final class Math extends Course {
        // Код класу
    }

    static final class Physics extends Course {
        // Код класу
    }

    public static void main(String[] args) {
        Course first = new Math();
        Course second = new Physics();
        System.out.println(first.getClass().getSimpleName());
        System.out.println(second.getClass().getSimpleName());
    }
}

class SealedAbstractDemo {
    static sealed abstract class Course permits Math, Physics {
        public abstract void courseDetails();
    }

    static final class Math extends Course {
        public void courseDetails() {
            System.out.println("Це курс з математики.");
        }
    }

    static final class Physics extends Course {
        public void courseDetails() {
            System.out.println("Це курс з фізики.");
        }
    }

    public static void main(String[] args) {
        Course first = new Math();
        Course second = new Physics();
        first.courseDetails();
        second.courseDetails();
    }
}

class SealedInterfaceDemo {
    sealed interface CourseIF permits Math, Physics {
        String courseName();
    }

    static final class Math implements CourseIF {
        public String courseName() {
            return "Курс математики";
        }
    }

    static final class Physics implements CourseIF {
        public String courseName() {
            return "Курс фізики";
        }
    }

    public static void main(String[] args) {
        CourseIF first = new Math();
        CourseIF second = new Physics();
        System.out.println(first.courseName());
        System.out.println(second.courseName());
    }
}

class PatternSwitch {
    public static void main(String[] args) {
        for (Object obj : new Object[] {"Java", 42, null, 2.5}) {
            switch (obj) {
                case Integer i -> System.out.println("Це ціле число: " + i);
                case String s -> System.out.println("Це рядок: " + s);
                case null -> System.out.println("Немає значення");
                default -> System.out.println("Інший тип");
            }
        }
    }
}

class ScheduleApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ScheduleApp::showWindow);
    }
    private static void showWindow() {
        JFrame frame = new JFrame("Розклад занять");
        JButton btn = new JButton("Додати новий курс");
        frame.add(btn);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class StudentApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentApp::showWindow);
    }
    private static void showWindow() {
        JFrame frame = new JFrame("Інформація про студента");
        JTextField nameField = new JTextField("Введіть ім'я");
        JButton submitButton = new JButton("Підтвердити");
        frame.add(nameField, "North");
        frame.add(submitButton, "South");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class UniversityApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(UniversityApp::showWindow);
    }
    private static void showWindow() {
        JFrame frame = new JFrame("Університетська програма");
        JPanel panel = new JPanel();
        JButton addButton = new JButton("Додати курс");
        panel.add(addButton);
        frame.add(panel);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class PanelApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(PanelApp::showWindow);
    }
    private static void showWindow() {
        JFrame frame = new JFrame("Панелі контейнерів");
        JPanel contentPanel = new JPanel();
        JButton addButton = new JButton("Додати курс");
        contentPanel.add(addButton);
        frame.setContentPane(contentPanel);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class LayoutApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(LayoutApp::showWindow);
    }
    private static void showWindow() {
        JFrame frame = new JFrame("Університетська програма");
        frame.setLayout(new BorderLayout());
        JButton addButton = new JButton("Додати курс");
        frame.add(addButton, BorderLayout.SOUTH);
        JButton editButton = new JButton("Редагувати курс");
        frame.add(editButton, BorderLayout.NORTH);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class SimpleSwingApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Перша програма на Swing");
            JLabel label = new JLabel("Ласкаво просимо до Java Swing!");
            frame.add(label);
            frame.setSize(300, 200);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}

class BorderLayoutApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(
            BorderLayoutApp::showWindow);
    }
    private static void showWindow() {
        JFrame frame = new JFrame("BorderLayout Програма");
        frame.setLayout(new BorderLayout());
        JButton northButton = new JButton("Північ");
        JButton southButton = new JButton("Південь");
        JButton eastButton = new JButton("Схід");
        JButton westButton = new JButton("Захід");
        JButton centerButton = new JButton("Центр");
        frame.add(northButton, BorderLayout.NORTH);
        frame.add(southButton, BorderLayout.SOUTH);
        frame.add(eastButton, BorderLayout.EAST);
        frame.add(westButton, BorderLayout.WEST);
        frame.add(centerButton, BorderLayout.CENTER);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class EventApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(EventApp::showWindow);
    }
    private static void showWindow() {
        JFrame frame = new JFrame("Обробка подій");
        JButton addButton = new JButton("Додати курс");
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Курс додано!");
            }
        });
        frame.add(addButton);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class EventListenerApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(EventListenerApp::showWindow);
    }
    private static void showWindow() {
        JFrame frame = new JFrame("Вибір елементів");
        String[] courses = {"Курс 1", "Курс 2", "Курс 3"};
        JList<String> courseList = new JList<>(courses);
        courseList.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    JOptionPane.showMessageDialog(null, "Обрано: " + courseList.getSelectedValue());
                }
            }
        });
        frame.add(new JScrollPane(courseList));
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class CourseRegistration implements ActionListener {
    JLabel label;
    CourseRegistration() {
        // Створити вікно
        JFrame frame = new JFrame("Реєстрація на курс");
        frame.setLayout(new FlowLayout());
        frame.setSize(360, 140);
        // Створити кнопку
        JButton registerButton = new JButton("Зареєструватися");
        registerButton.addActionListener(this);
        // Створити мітку для виведення результату
        label = new JLabel("Натисніть кнопку для реєстрації.");
        // Додати кнопку та мітку до вікна
        frame.add(registerButton);
        frame.add(label);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
    // Метод обробки події натискання кнопки
    public void actionPerformed(ActionEvent ae) {
        label.setText("Ви успішно зареєстровані на курс!");
    }
    public static void main(String[] args) {
        // Створити GUI у потоці EDT
        SwingUtilities.invokeLater(CourseRegistration::new);
    }
}

class StudentNameDemo implements ActionListener {
    JTextField nameField;
    JLabel label;
    StudentNameDemo() {
        // Створити вікно
        JFrame frame = new JFrame("Введіть ім'я студента");
        frame.setLayout(new FlowLayout());
        frame.setSize(300, 120);
        // Створити текстове поле
        nameField = new JTextField(10);
        nameField.addActionListener(this);
        // Створити кнопку Reverse
        JButton reverseButton = new JButton("Перевернути");
        reverseButton.addActionListener(this);
        // Створити мітку для виведення результату
        label = new JLabel("Введіть ім'я студента: ");
        // Додати компоненти до вікна
        frame.add(label);
        frame.add(nameField);
        frame.add(reverseButton);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
    // Метод обробки подій
    public void actionPerformed(ActionEvent ae) {
        String studentName = nameField.getText();
        String reversedName = new StringBuilder(studentName).reverse().toString();
        nameField.setText(reversedName);
    }
    public static void main(String[] args) {
        // Створити GUI у потоці EDT
        SwingUtilities.invokeLater(StudentNameDemo::new);
    }
}

class CourseSelectionDemo implements ItemListener {
    JLabel selectedLabel, changedLabel;
    JCheckBox course1, course2, course3;
    CourseSelectionDemo() {
        // Створити вікно
        JFrame frame = new JFrame("Вибір курсів");
        frame.setLayout(new FlowLayout());
        frame.setSize(420, 160);
        // Створити прапорці
        course1 = new JCheckBox("Програмування");
        course2 = new JCheckBox("Алгоритми");
        course3 = new JCheckBox("Мережі");
        // Додати слухачів подій
        course1.addItemListener(this);
        course2.addItemListener(this);
        course3.addItemListener(this);
        // Створити мітки для відображення інформації
        selectedLabel = new JLabel("Обрані курси: ");
        changedLabel = new JLabel("");
        // Додати компоненти до вікна
        frame.add(course1);
        frame.add(course2);
        frame.add(course3);
        frame.add(changedLabel);
        frame.add(selectedLabel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // Обробка подій прапорців
        public void itemStateChanged(ItemEvent ie) {
            String str = "";
            JCheckBox cb = (JCheckBox) ie.getItem();
            if (cb.isSelected()) {
                changedLabel.setText(cb.getText() + " обраний.");
            } else {
                changedLabel.setText(cb.getText() + " знятий.");
            }

            if (course1.isSelected()) str += "Програмування ";
            if (course2.isSelected()) str += "Алгоритми ";
            if (course3.isSelected()) str += "Мережі ";

            selectedLabel.setText("Обрані курси: " + str);
        }

        public static void main(String[] args) {
            // Створити GUI у потоці EDT
            SwingUtilities.invokeLater(CourseSelectionDemo::new);
        }
    }

class CourseListDemo implements ListSelectionListener {
    JList<String> courseList;
    JLabel selectedLabel;
    JScrollPane scrollPane;
    CourseListDemo() {
        // Створити вікно
        JFrame frame = new JFrame("Вибір курсів");
        frame.setLayout(new FlowLayout());
        frame.setSize(300, 190);
        // Створити масив курсів
        String[] courses = { "Програмування", "Алгоритми", "Мережі", "Бази даних", "Штучний інтелект" };
        // Створити JList з курсами
        courseList = new JList<>(courses);        courseList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // Додати прокрутку
        scrollPane = new JScrollPane(courseList);
        scrollPane.setPreferredSize(new Dimension(120, 90));
        // Створити мітку для відображення вибору
        selectedLabel = new JLabel("Виберіть курс");
        // Додати слухача подій для списку
        courseList.addListSelectionListener(this);
        // Додати компоненти до вікна
        frame.add(scrollPane);
        frame.add(selectedLabel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // Обробка подій вибору в списку
        public void valueChanged(ListSelectionEvent e) {
            if (!e.getValueIsAdjusting()) {
                String selectedCourse = courseList.getSelectedValue();
                selectedLabel.setText("Вибрано курс: " + selectedCourse);
            }
        }

        public static void main(String[] args) {
            // Створити GUI у потоці EDT
            SwingUtilities.invokeLater(CourseListDemo::new);
        }
    }

class LambdaButtonDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Лямбда приклад");
            frame.setSize(300, 140);
            frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);
            JButton button = new JButton("Натисніть мене");
            button.addActionListener(e ->
                JOptionPane.showMessageDialog(frame,
                    "Ви натиснули кнопку!"));
            frame.add(button);
            frame.setVisible(true);
        });
    }
}
