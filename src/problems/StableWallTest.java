package problems;

import static problems.StableWall.solveAll;

public class StableWallTest {
    static void main(String[] args) {
        String[][] tests = {
                { "#..#", "####", "...#", "#..#" },          // YES
                { "#.", ".#" },                               // NO
                { "..." },                                    // YES
                { "#", ".", "#", "." },                       // YES
                { "##.", "#..", ".##" },                      // NO
                { "#.", "##", ".." },                         // YES
                { "##.", "..#" }                              // NO
        };

        String[] results = solveAll(tests);
        for (String res : results) {
            System.out.println(res);
        }
    }
}
