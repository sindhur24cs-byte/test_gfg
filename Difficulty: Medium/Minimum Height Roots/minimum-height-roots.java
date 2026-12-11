import java.util.*;

class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        ArrayList<Integer> result = new ArrayList<>();
        if (V <= 2) {
            for (int i = 0; i < V; i++) {
                result.add(i);
            }
            return result;
        }

        int[] degree = new int[V];
        Queue<Integer> leaves = new ArrayDeque<>();

        for (int i = 0; i < V; i++) {
            degree[i] = adj.get(i).size();
            if (degree[i] == 1) {
                leaves.offer(i);
            }
        }

        int remaining = V;
        while (remaining > 2) {
            int leafCount = leaves.size();
            remaining -= leafCount;

            for (int i = 0; i < leafCount; i++) {
                int leaf = leaves.poll();
                for (int neighbor : adj.get(leaf)) {
                    degree[neighbor]--;
                    if (degree[neighbor] == 1) {
                        leaves.offer(neighbor);
                    }
                }
            }
        }

        while (!leaves.isEmpty()) {
            result.add(leaves.poll());
        }
        return result;
    }
}