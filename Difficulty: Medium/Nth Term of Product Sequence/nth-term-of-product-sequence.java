class Solution {
    private static final long MOD = 1_000_000_007L;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        long[] F = new long[n + 1];
        long prod = 1;

        for (int i = 0; i < k; i++) {
            F[i] = arr[i] % MOD;
            prod = (prod * F[i]) % MOD;
        }

        for (int i = k; i <= n; i++) {
            F[i] = prod;
            // Slide the window: multiply by F[i] and divide by F[i - k]
            prod = (prod * F[i]) % MOD;
            prod = (prod * modInverse(F[i - k])) % MOD;
        }

        return (int) F[n];
    }

    private long modInverse(long x) {
        return modPow(x, MOD - 2);
    }

    private long modPow(long base, long exp) {
        long res = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                res = (res * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return res;
    }
}