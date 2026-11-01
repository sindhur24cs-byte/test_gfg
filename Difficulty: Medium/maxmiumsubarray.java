class Solution {
    public int maximumSubarray(int[] arr) {
        int noSquare = arr[0];
        int oneSquare = arr[0] * arr[0];
        int ans = Math.max(noSquare, oneSquare);

        for (int i = 1; i < arr.length; i++) {
            int x = arr[i];

            int newOne = Math.max(oneSquare + x,
                         x * x + Math.max(0, noSquare));

            int newNo = Math.max(x, noSquare + x);

            noSquare = newNo;
            oneSquare = newOne;

            ans = Math.max(ans, Math.max(noSquare, oneSquare));
        }

        return ans;
    }
}
