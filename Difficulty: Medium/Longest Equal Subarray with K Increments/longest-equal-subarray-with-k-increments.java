import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        Deque<Integer> dq = new ArrayDeque<>(); // decreasing deque of indices
        long sum = 0;
        int l = 0, maxLen = 0;

        for (int r = 0; r < n; r++) {
            sum += arr[r];

            // Maintain decreasing order for window maximum
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[r]) {
                dq.pollLast();
            }
            dq.addLast(r);

            // Shrink window if cost to raise all elements to max exceeds k
            while (l <= r && (long) arr[dq.peekFirst()] * (r - l + 1) - sum > k) {
                sum -= arr[l];
                if (dq.peekFirst() == l) {
                    dq.pollFirst();
                }
                l++;
            }

            maxLen = Math.max(maxLen, r - l + 1);
        }

        return maxLen;
    }
}