package automaton;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FiniteAutomaton automaton = new FiniteAutomaton();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введіть рядок:");
            if (scanner.hasNextLine()) {
                String text = scanner.nextLine();
                System.out.println("Кінцевий стан: " + automaton.recognize(text));
            }
        }
    }
}
