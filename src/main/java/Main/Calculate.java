package Main;

public class Calculate {
    public static int calculateScore(int enemyType, int timePlayed, int comboCount) {
        // Validation
        /*if (enemyType < 0 || enemyType > 2) return -1;
        if (timePlayed < 0 || timePlayed > 10000) return -1;
        if (comboCount < 0 || comboCount > 100) return -1;*/

        // Điểm cơ bản theo loại quái
        int baseScore = 0;
        if (enemyType == 0) {
            baseScore = 10;       // Small
        } else if (enemyType == 1) {
            baseScore = 30;       // Medium
        } else if (enemyType == 2) {
            baseScore = 100;      // Large
        }

        // Time bonus
        double timeBonus = 1.0;
        if (timePlayed <= 60) {
            timeBonus = 1.0;
        } else if (timePlayed <= 180) {
            timeBonus = 1.5;
        } else {
            timeBonus = 2.0;
        }

        // Combo bonus
        double comboBonus = 0.0;
        if (comboCount <= 5) {
            comboBonus = 0.0;
        } else if (comboCount <= 15) {
            comboBonus = 0.2;
        } else {
            comboBonus = 0.5;
        }

        // Tính điểm cuối
        return (int) (baseScore * (1 + comboBonus) * timeBonus);
    }
}
