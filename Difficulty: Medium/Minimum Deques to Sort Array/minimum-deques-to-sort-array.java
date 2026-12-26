import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        if (n <= 1) return n;

        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }

        // Sort by element value ascending
        Arrays.sort(pairs, Comparator.comparingInt(a -> a[0]));

        int deques = 1;
        // dir = -1 (decreasing allowed), dir = 1 (increasing only)
        int dir = -1;

        for (int i = 1; i < n; i++) {
            int prevPos = pairs[i - 1][1];
            int currPos = pairs[i][1];

            if (dir == -1) {
                if (currPos > prevPos) {
                    dir = 1; // Switch from decreasing to increasing
                }
            } else { // dir == 1
                if (currPos < prevPos) {
                    deques++; // Start a new deque
                    dir = -1;
                }
            }
        }

        return deques;
    }
}