import java.util.Arrays;

class Solution {
    int getMinDiff(int[] arr, int k) {
        int n = arr.length;
        Arrays.sort(arr);

        // Initial difference if all towers are increased or all decreased
        int ans = arr[n - 1] - arr[0];

        for (int i = 1; i < n; i++) {
            // Skip if decreasing arr[i] makes it negative
            if (arr[i] - k < 0) {
                continue;
            }

            int minHeight = Math.min(arr[0] + k, arr[i] - k);
            int maxHeight = Math.max(arr[i - 1] + k, arr[n - 1] - k);

            ans = Math.min(ans, maxHeight - minHeight);
        }

        return ans;
    }
}