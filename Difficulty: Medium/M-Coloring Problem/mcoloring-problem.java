
import java.util.*;

class Solution {

    boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int v = adj.size();
        int[] color = new int[v];

        return solve(0, v, m, adj, color);
    }

    boolean solve(int node, int v, int m,
                  ArrayList<ArrayList<Integer>> adj, int[] color) {

        if (node == v) {
            return true;
        }

        for (int c = 1; c <= m; c++) {

            boolean safe = true;

            for (int i = 0; i < adj.get(node).size(); i++) {
                int neighbour = adj.get(node).get(i);

                if (color[neighbour] == c) {
                    safe = false;
                    break;
                }
            }

            if (safe) {
                color[node] = c;

                if (solve(node + 1, v, m, adj, color)) {
                    return true;
                }

                color[node] = 0;
            }
        }

        return false;
    }
}
