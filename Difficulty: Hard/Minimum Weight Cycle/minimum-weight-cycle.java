
class Solution {

    static int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int V = adj.size();

        int ans = Integer.MAX_VALUE;

        for (int u = 0; u < V; u++) {

            for (ArrayList<Integer> edge : adj.get(u)) {

                int v = edge.get(0);
                int w = edge.get(1);

                if (u < v) {

                    long dist = dijkstra(adj, V, u, v);

                    if (dist != Long.MAX_VALUE) {
                        ans = (int)Math.min(ans, dist + w);
                    }
                }
            }
        }

        return ans;
    }

    static long dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                         int V, int src, int dest) {

        long[] dist = new long[V];

        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[0], b[0])
        );

        dist[src] = 0;

        pq.add(new long[]{0, src});

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            long d = curr[0];
            int node = (int)curr[1];

            if (d > dist[node]) {
                continue;
            }

            for (ArrayList<Integer> edge : adj.get(node)) {

                int adjNode = edge.get(0);
                int weight = edge.get(1);

                // Ignore the edge being removed
                if ((node == src && adjNode == dest) ||
                    (node == dest && adjNode == src)) {
                    continue;
                }

                if (dist[adjNode] > dist[node] + weight) {

                    dist[adjNode] = dist[node] + weight;

                    pq.add(new long[]{dist[adjNode], adjNode});
                }
            }
        }

        return dist[dest];
    }
}
