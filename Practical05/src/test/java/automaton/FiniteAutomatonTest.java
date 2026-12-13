package automaton;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FiniteAutomatonTest {
    private final FiniteAutomaton automaton = new FiniteAutomaton();

    @ParameterizedTest
    @CsvSource({
            "'', S",
            "abc, S",
            "abcT, 1",
            "abcTE, 2",
            "abcTES, 3",
            "TEST, F",
            "abcTESTabc, F",
            "TESTabc, F",
            "abcTEST, F",
            "TESTTEST, F",
            "test, S",
            "TESTt, F",
            "T E S T, 1",
            "ТEST, S"
    })
    void testFinalState(String text, String expected) {
        assertEquals(expected, automaton.recognize(text));
    }

    @ParameterizedTest
    @CsvSource({
            "T, 1", "E, S", "S, S", "X, S",
            "TT, 1", "TE, 2", "TS, S", "TX, S",
            "TET, 1", "TEE, S", "TES, 3", "TEX, S",
            "TEST, F", "TESE, S", "TESS, S", "TESX, S",
            "TESTT, F", "TESTE, F", "TESTS, F", "TESTX, F"
    })
    void testTransitions(String text, String expected) {
        assertEquals(expected, automaton.recognize(text));
    }

    @ParameterizedTest
    @ValueSource(strings = {"TTEST", "TETEST", "TTTEST", "abcTTESTabc",
            "abcTETESTabc", "TETETEST", "TTESTTEST"})
    void testOverlappingPrefixes(String text) {
        assertEquals("F", automaton.recognize(text));
    }
}
