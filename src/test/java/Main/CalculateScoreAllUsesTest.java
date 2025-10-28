package Main;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("All-Uses coverage for calculateScore")
class CalculateScoreAllUsesTest {

    // Giả sử bạn đã có hàm cần test:
    // int calculateScore(int enemyType, int timePlayed, int comboCount);

    @ParameterizedTest(name = "{0}: E={1}, T={2}, C={3} -> expected {4}")
    @CsvSource({
            // ID ,  E ,  T  ,  C , Expected
            "T1,   0 ,  30 ,  3 ,  10",
            "T2,   0 , 120 , 10 ,  18",
            "T3,   0 , 300 , 20 ,  30",
            "T4,   1 ,  30 ,  3 ,  30",
            "T5,   1 , 120 , 10 ,  54",
            "T6,   1 , 300 , 20 ,  90",
            "T7,   2 ,  30 ,  3 , 100",
            "T8,   2 , 120 , 10 , 180",
            "T9,   2 , 300 , 20 , 300"
    })
    void allUses(String id, int enemyType, int timePlayed, int comboCount, int expected) {
        int actual = calculateScore(enemyType, timePlayed, comboCount);
        assertEquals(expected, actual, () -> id + " failed");
    }

    // Nếu bạn cần stub tạm cho demo:
    int calculateScore(int enemyType, int timePlayed, int comboCount) {
        int baseScore;
        if (enemyType == 0)      baseScore = 10;
        else if (enemyType == 1) baseScore = 30;
        else                     baseScore = 100;

        double timeBonus;
        if (timePlayed <= 60)         timeBonus = 1.0;
        else if (timePlayed <= 180)   timeBonus = 1.5;
        else                          timeBonus = 2.0;

        double comboBonus;
        if (comboCount <= 5)          comboBonus = 0.0;
        else if (comboCount <= 15)    comboBonus = 0.2;
        else                          comboBonus = 0.5;

        return (int)(baseScore * (1 + comboBonus) * timeBonus);
    }
}
