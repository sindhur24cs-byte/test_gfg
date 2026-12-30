import java.util.Arrays;

class Solution {
    public long minTime(int[] times) {
        Arrays.sort(times);
        int n = times.length;
        long totalTime = 0;

        // While 4 or more people remain, move the two slowest across
        while (n >= 4) {
            long strategy1 = 2L * times[0] + times[n - 2] + times[n - 1];
            long strategy2 = times[0] + 2L * times[1] + times[n - 1];

            totalTime += Math.min(strategy1, strategy2);
            n -= 2;
        }

        // Handle remaining 1, 2, or 3 people
        if (n == 3) {
            totalTime += times[0] + times[1] + times[2];
        } else if (n == 2) {
            totalTime += times[1];
        } else if (n == 1) {
            totalTime += times[0];
        }

        return totalTime;
    }
}