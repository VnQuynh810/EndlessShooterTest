package Main;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("Decision Table R1–R12 for calculateScore")
public class GameScoreDecisionTableTest {

    @ParameterizedTest(name = "{0}: E={1}, T={2}, C={3} -> expected {4}")
    @CsvSource({
            // Rule,  E,   T,     C,   Expected
            "R1,     1,   60,    5,   30",
            "R2,     1,   60,    6,   36",
            "R3,     1,   60,    16,  45",
            "R4,     1,   120,   5,   45",
            "R5,     1,   120,   6,   54",
            "R6,     1,   120,   16,  67",
            "R7,     1,   181,   5,   60",
            "R8,     1,   181,   6,   72",
            "R9,     -1,  60,    10,  -1",
            "R10,    1,   -1,    5,   -1",
            "R11,    1,   60,    -1,  -1",
            "R12,    3,   10001, 101, -1"
    })
    void testRules(String rule, int enemyType, int timePlayed, int comboCount, int expected) {
        int actual = Calculate.calculateScore(enemyType, timePlayed, comboCount);
        assertEquals(expected, actual, "Sai ở " + rule);
    }
}
