package automaton;

public class FiniteAutomaton {
    public String recognize(String text) {
        String state = "S";

        for (int i = 0; i < text.length(); i++) {
            char symbol = text.charAt(i);

            switch (state) {
                case "S":
                    state = symbol == 'T' ? "1" : "S";
                    break;
                case "1":
                    if (symbol == 'E') {
                        state = "2";
                    } else if (symbol == 'T') {
                        state = "1";
                    } else {
                        state = "S";
                    }
                    break;
                case "2":
                    if (symbol == 'S') {
                        state = "3";
                    } else if (symbol == 'T') {
                        state = "1";
                    } else {
                        state = "S";
                    }
                    break;
                case "3":
                    state = symbol == 'T' ? "F" : "S";
                    break;
                case "F":
                    break;
            }
        }

        return state;
    }
}
