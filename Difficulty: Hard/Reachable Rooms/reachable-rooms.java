import java.util.*;

class Solution {
    public int reachableRooms(int n, int[][] gates) {
        List<List<Integer>> adj = new ArrayList<>(n + 1);
        List<List<Integer>> revAdj = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
            revAdj.add(new ArrayList<>());
        }

        for (int[] g : gates) {
            int u = g[0], v = g[1];
            adj.get(u).add(v);
            revAdj.get(v).add(u);
        }

        // Step 1: Order nodes by finish time in original graph
        boolean[] visited = new boolean[n + 1];
        Deque<Integer> order = new ArrayDeque<>();

        for (int start = 1; start <= n; start++) {
            if (visited[start]) continue;
            visited[start] = true;
            Deque<int[]> stack = new ArrayDeque<>();
            stack.push(new int[]{start, 0});

            while (!stack.isEmpty()) {
                int[] top = stack.peek();
                int u = top[0];
                List<Integer> neighbors = adj.get(u);
                if (top[1] < neighbors.size()) {
                    int v = neighbors.get(top[1]++);
                    if (!visited[v]) {
                        visited[v] = true;
                        stack.push(new int[]{v, 0});
                    }
                } else {
                    stack.pop();
                    order.push(u);
                }
            }
        }

        // Step 2: Find SCCs on reversed graph
        int[] sccId = new int[n + 1];
        int[] sccSize = new int[n + 1];
        int sccCount = 0;

        while (!order.isEmpty()) {
            int start = order.pop();
            if (sccId[start] != 0) continue;

            sccCount++;
            sccId[start] = sccCount;
            int size = 0;

            Deque<Integer> q = new ArrayDeque<>();
            q.push(start);
            while (!q.isEmpty()) {
                int u = q.pop();
                size++;
                for (int v : revAdj.get(u)) {
                    if (sccId[v] == 0) {
                        sccId[v] = sccCount;
                        q.push(v);
                    }
                }
            }
            sccSize[sccCount] = size;
        }

        // Step 3: Count out-degree of each SCC in original graph
        boolean[] hasOutgoing = new boolean[sccCount + 1];
        for (int u = 1; u <= n; u++) {
            int cu = sccId[u];
            for (int v : adj.get(u)) {
                int cv = sccId[v];
                if (cu != cv) {
                    hasOutgoing[cu] = true;
                }
            }
        }

        int sinkSccCount = 0;
        int sinkRooms = 0;
        for (int c = 1; c <= sccCount; c++) {
            if (!hasOutgoing[c]) {
                sinkSccCount++;
                sinkRooms = sccSize[c];
            }
        }

        return sinkSccCount == 1 ? sinkRooms : 0;
    }
}