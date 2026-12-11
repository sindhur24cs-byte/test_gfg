import java.util.*;

class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        if (v <= 1) {
            return 0;
        }

        // Pass 1: find farthest vertex from 0
        int[] first = bfsFarthest(0, v, adj);
        int u = first[0];

        // Pass 2: find farthest vertex and max distance from u
        int[] second = bfsFarthest(u, v, adj);
        return second[1];
    }

    // Returns int[]{farthestVertex, distanceFromStart}
    private int[] bfsFarthest(int start, int v, ArrayList<ArrayList<Integer>> adj) {
        int[] dist = new int[v];
        Arrays.fill(dist, -1);
        dist[start] = 0;

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);

        int farthestNode = start;
        int maxDist = 0;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            if (dist[curr] > maxDist) {
                maxDist = dist[curr];
                farthestNode = curr;
            }
            for (int nxt : adj.get(curr)) {
                if (dist[nxt] == -1) {
                    dist[nxt] = dist[curr] + 1;
                    queue.offer(nxt);
                }
            }
        }

        return new int[]{farthestNode, maxDist};
    }
}