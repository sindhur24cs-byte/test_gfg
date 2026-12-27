class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        if (n < 3 || (long) n > 2L * (r - l) + 1) {
            return new int[]{-1};
        }

        int dec = Math.min(n - 2, r - l);
        int inc = n - 1 - dec;

        int[] result = new int[n];
        int idx = 0;

        // Strictly increasing part before peak
        for (int i = r - inc; i < r; i++) {
            result[idx++] = i;
        }

        // Peak element
        result[idx++] = r;

        // Strictly decreasing part after peak
        for (int i = r - 1; i >= r - dec; i--) {
            result[idx++] = i;
        }

        return result;
    }
}