class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        return (int) (countAtMost(arr, r) - countAtMost(arr, l - 1));
    }

    private long countAtMost(int[] arr, int bound) {
        long total = 0;
        long run = 0;

        for (int x : arr) {
            if (x <= bound) {
                run++;
                total += run;
            } else {
                run = 0;
            }
        }

        return total;
    }
}