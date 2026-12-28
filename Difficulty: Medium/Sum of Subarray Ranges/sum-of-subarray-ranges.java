import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long total = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Add contribution of every element as subarray maximum
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] < arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                total += (long) arr[mid] * (mid - left) * (right - mid);
            }
            stack.push(i);
        }

        stack.clear();

        // 2. Subtract contribution of every element as subarray minimum
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] > arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                total -= (long) arr[mid] * (mid - left) * (right - mid);
            }
            stack.push(i);
        }

        return (int) total;
    }
}