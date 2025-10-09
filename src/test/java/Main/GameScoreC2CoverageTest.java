package Main;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("C2 Coverage Test for calculateScore")
public class GameScoreC2CoverageTest {

    @ParameterizedTest(name = "{0}: E={1}, T={2}, C={3} -> expected {4}")
    @CsvSource({
            // TestID, E,  T,   C,  Expected
            "TC1,     0,  60,  5,   10",
            "TC2,     1,  120, 10,  54",
            "TC3,     2,  181, 16,  300",
            "TC4,     3,  61,  6,   0"
    })
    void testC2Coverage(String testId, int enemyType, int timePlayed, int comboCount, int expected) {
        int actual = Calculate.calculateScore(enemyType, timePlayed, comboCount);
        assertEquals(expected, actual, "Sai ở " + testId);
    }
}
