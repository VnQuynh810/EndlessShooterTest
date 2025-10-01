package Main;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("Decision-Table & Boundary Cases for calculateScore")
public class GameScoreTest {

    @ParameterizedTest(name = "Row {0}: E={1}, T={2}, C={3} -> expected {4}")
    @CsvSource(value = {
            // Thứ tự, E,   T,     C,    Expected
            "1,   0,   100,  10,   18",
            "2,   1,   100,  10,   54",
            "3,   1,   100,  10,   54",
            "4,   2,   100,  10,   180",
            "5,   1,   0,    10,   36",
            "6,   1,   1,    10,   36",
            "7,   1,   9999, 10,   72",
            "8,   1,   10000,10,   72",
            "9,   1,   100,  0,    45",
            "10,  1,   100,  1,    45",
            "11,  1,   100,  99,   67",
            "12,  1,   100,  100,  67",
            "13,  1,   100,  10,   54",
            // Các ca invalid theo ràng buộc -> expected -1
            "14,  -1,  100,  10,   -1",
            "15,  3,   100,  10,   -1",
            "16,  1,   -1,   10,   -1",
            "17,  1,   10001,10,   -1",
            "18,  1,   100,  -1,   -1",
            "19,  1,   100,  101,  -1",
            // Biên time & combo
            "20,  1,   60,   10,   36",
            "21,  1,   61,   10,   54",
            "22,  1,   180,  10,   54",
            "23,  1,   181,  10,   72",
            "24,  1,   100,  5,    45",
            "25,  1,   100,  6,    54",
            "26,  1,   100,  15,   54",
            "27,  1,   100,  16,   67"
    })
    void testTableRows(int rowNo, int enemyType, int timePlayed, int comboCount, int expected) {
        int actual = Calculate.calculateScore(enemyType, timePlayed, comboCount);
        assertEquals(expected, actual, "Sai ở dòng #" + rowNo);
    }
}
