package problems;

/**
 * The quiet hour lasts from minute l to minute r, inclusive. If a ring is scheduled for any of these minutes, it is postponed until minute r+1.
 * Only when the alarm actually rings does it schedule the next ring for exactly d minutes later.
 * Minute numbers keep increasing, even after midnight. At what minute will the alarm ring for the k-th time?
 * Input
 * Each test contains multiple test cases. The first line contains the number of test cases t (1≤t≤103). The description of the test cases follows.
 * The only line of each test case contains five integers a, d, l, r, and k (0≤a≤1000, 1≤d≤100, 0≤l≤r≤1000, 1≤k≤100). Here, a and d are the alarm settings, l and r are the first and last minutes of the quiet hour, and k is the ring number.
 * Output
 * For each test case, print the minute when the alarm rings for the k-th time.
 */
public class QuietHourAlarm {

    /**
     * EXPLANATION.
     * The alarm starts with its first ring scheduled at minute a.
     * <p>
     * Whenever a ring is actually triggered (not merely scheduled), the next ring is scheduled exactly d minutes later.
     * If a scheduled time t falls inside the quiet interval [l, r], the ring is postponed to minute r+1.
     * <p>
     * (The next schedule is still computed from the actual ringing time, not from the original scheduled time.)
     * Because k ≤ 100 and all other parameters are tiny (≤ 1000), a straightforward simulation is sufficient and easiest to reason about.
     * <p>
     * current = a
     * for i = 1 to k:
     * if current is inside [l, r]:
     * current = r + 1
     * // current is now the i-th actual ringing time
     * if i == k:
     * answer = current
     * break
     * current += d          // schedule the next ring
     */

    public static long getKthRing(int a, int d, int l, int r, int k) {
        long current = a;
        for (int i = 1; i <= k; i++) {
            if (current >= l && current <= r) {
                current = r + 1L;
            }
            if (i == k) {
                return current;
            }
            current += d;
        }
        return -1; // unreachable
    }

    /**
     * tests[i] = {a, d, l, r, k}
     * Returns an array of answers for every test case.
     */
    public static long[] solveAll(int[][] tests) {
        long[] answers = new long[tests.length];
        for (int i = 0; i < tests.length; i++) {
            int[] t = tests[i];
            answers[i] = getKthRing(t[0], t[1], t[2], t[3], t[4]);
        }
        return answers;
    }
}
