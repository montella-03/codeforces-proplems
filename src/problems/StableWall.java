package problems;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * You may stack the layers in any order, using each layer exactly once. A layer cannot be shifted, rotated, or flipped: its cell j always stays in column j. Empty layers and equal layers are allowed.
 * The wall is stable if every brick outside the bottom layer has a brick directly below it. Can you build a stable wall?
 * Input
 * Each test contains multiple test cases. The first line contains the number of test cases t (1≤t≤104). The description of the test cases follows.
 * The first line of each test case contains two integers n and m (1≤n,m≤100) — the number of layers and the width of the wall.
 * The next n lines contain strings s1,s2,…,sn, each of length m and consisting only of '#' and '.'. These strings describe the layers. Empty layers and equal layers are allowed.
 * It is guaranteed that the sum of n⋅m over all test cases does not exceed 2⋅105.
 * Output
 * For each test case, print "YES" if a stable wall can be built, and "NO" otherwise.
 * You can output the answer in any case (upper or lower). For example, the strings "yEs", "yes", "Yes", and "YES" will be recognized as positive responses.
 * <p>
 * <p>
 * Solution Explanation.
 * A wall is stable if and only if, in every column, all bricks (#) form a contiguous block sitting on the ground (i.e. from the bottom upwards there are zero or more # followed by only .).Because the same global order of layers is used for every column, this requirement translates into a set of ordering constraints:
 * For each column $j$, let $A_j$ be the layers that contain a # in column $j$ and $B_j$ the layers that contain a . in column $j$.
 * Every layer of $A_j$ must appear strictly below every layer of $B_j$.
 * These pairwise “must-be-below” relations can be modelled by a directed graph on the $n$ layers:
 * add an edge $x\to y$ whenever layer $x$ must be placed below layer $y$.
 * A feasible stacking order exists exactly when this graph is a DAG (i.e. contains no cycle).  In that case any topological order is a valid bottom-to-top order of the layers.Algorithm
 * Build the constraint graph:
 * - for every column collect the two lists $A$ and $B$;
 *  -for every pair $(x\in A,\; y\in B)$ insert the edge $x\to y$ (and increase the in-degree of $y$).
 * <p>
 * Run Kahn’s algorithm (or any cycle-detection DFS).If a topological order of all $n$ vertices is obtained, answer YES, otherwise NO.
 * Complexity
 * Graph construction: $O(\sum |A_j|\cdot|B_j|)$.Because $\sum n\cdot m\le 2\cdot10^5$ the total number of edges over all test cases stays comfortably under a few million.
 * Topological sort: $O(n+e)$ per test case, which is negligible for $n\le100$.
 */


public class StableWall {
    /**
     * layers[i] is the i-th layer (string of length m consisting of '#' and '.').
     * Returns "YES" if the layers can be stacked into a stable wall, "NO" otherwise.
     */
    public static String canBuildStableWall(String[] layers) {
        int n = layers.length;
        if (n == 0) return "YES";
        int m = layers[0].length();

        // adjacency list + in-degrees
        List<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
        int[] indeg = new int[n];

        // build constraints column by column
        for (int j = 0; j < m; j++) {
            List<Integer> hasBrick = new ArrayList<>();
            List<Integer> hasEmpty = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if (layers[i].charAt(j) == '#') hasBrick.add(i);
                else hasEmpty.add(i);
            }
            // every brick-layer must be below every empty-layer
            for (int x : hasBrick) {
                for (int y : hasEmpty) {
                    adj[x].add(y);
                    indeg[y]++;
                }
            }
        }

        // Kahn's algorithm (topological order)
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indeg[i] == 0) q.add(i);
        }
        int processed = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            processed++;
            for (int v : adj[u]) {
                if (--indeg[v] == 0) q.add(v);
            }
        }

        return processed == n ? "YES" : "NO";
    }

    /**
     * Each element of tests is a String[] representing one test case's layers.
     * Returns an array of answers ("YES"/"NO") for every test case.
     */
    public static String[] solveAll(String[][] tests) {
        String[] answers = new String[tests.length];
        for (int i = 0; i < tests.length; i++) {
            answers[i] = canBuildStableWall(tests[i]);
        }
        return answers;
    }
}
