
import java.util.*;

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        int[] visited = new int[n];
        int[] time = new int[n];

        int ans = -1;
        int t = 1;

        for (int i = 0; i < n; i++) {

            if (visited[i] == 1)
                continue;

            int curr = i;
            int start = t;

            while (curr != -1 && visited[curr] == 0) {

                visited[curr] = 1;
                time[curr] = t++;

                if (adj.get(curr).size() == 0)
                    curr = -1;
                else
                    curr = adj.get(curr).get(0);
            }

            if (curr != -1 && time[curr] >= start) {
                ans = Math.max(ans, t - time[curr]);
            }
        }

        return ans;
    }
}
