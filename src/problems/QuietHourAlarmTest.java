package problems;

public class QuietHourAlarmTest {
    static void main(String[] args) {
        int[][] tests = {
                {2, 3, 5, 8, 4},
                {4, 2, 3, 5, 3},
                {1, 10, 3, 5, 3},
                {0, 1, 0, 0, 1},
                {7, 2, 1, 5, 2},
                {2, 3, 1, 3, 2},
                {0, 1, 0, 1000, 1}
        };

        for (int[] test : tests) {
            System.out.println(QuietHourAlarm.getKthRing(
                    test[0], test[1], test[2], test[3], test[4]));
        }
    }
}
