import java.util.ArrayList;

class Solution {
    private int[] bit;
    private int n;

    private void update(int idx, int val) {
        for (; idx <= n; idx += idx & -idx) {
            bit[idx] += val;
        }
    }

    // Binary lifting on Fenwick Tree to find the k-th (1-indexed) empty slot
    private int findKth(int k) {
        int idx = 0;
        int bitMask = Integer.highestOneBit(n);
        for (; bitMask > 0; bitMask >>= 1) {
            int nextIdx = idx + bitMask;
            if (nextIdx <= n && bit[nextIdx] < k) {
                k -= bit[nextIdx];
                idx = nextIdx;
            }
        }
        return idx + 1;
    }

    public ArrayList<Integer> rotation(int n) {
        this.n = n;
        this.bit = new int[n + 1];
        int[] res = new int[n];

        // Initially, all n slots are empty (value = 1)
        for (int i = 1; i <= n; i++) {
            update(i, 1);
        }

        int pos = 0;
        int empty = n;

        for (int k = 1; k <= n; k++) {
            pos = (pos + k) % empty;
            int slot = findKth(pos + 1); // 1-indexed actual position
            res[slot - 1] = k;
            update(slot, -1); // Mark slot as filled
            empty--;
        }

        ArrayList<Integer> ans = new ArrayList<>(n);
        for (int val : res) {
            ans.add(val);
        }
        return ans;
    }
}