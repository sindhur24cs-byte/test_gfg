import java.util.*;

class Solution {
    public int minDecreasingSub(List<Integer> arr) {
        List<Integer> tails = new ArrayList<>();

        for (int x : arr) {
            // Find the first tail strictly greater than x
            int lo = 0, hi = tails.size();
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (tails.get(mid) > x) {
                    hi = mid;
                } else {
                    lo = mid + 1;
                }
            }

            if (lo == tails.size()) {
                tails.add(x);
            } else {
                tails.set(lo, x);
            }
        }

        return tails.size();
    }

    // Optional overload if another test calls it with an int[]
    public int minPartitions(int[] arr) {
        List<Integer> list = new ArrayList<>(arr.length);
        for (int x : arr) list.add(x);
        return minDecreasingSub(list);
    }
}