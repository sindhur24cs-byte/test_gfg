
class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < V; i++) {

            int[] dist = new int[V];
            int[] parent = new int[V];

            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);

            Queue<Integer> q = new LinkedList<>();

            q.add(i);
            dist[i] = 0;

            while (!q.isEmpty()) {

                int node = q.poll();

                for (int v : adj.get(node)) {

                    if (dist[v] == -1) {
                        dist[v] = dist[node] + 1;
                        parent[v] = node;
                        q.add(v);
                    }
                    else if (parent[node] != v) {
                        ans = Math.min(ans, dist[node] + dist[v] + 1);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
