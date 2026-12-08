
class Solution {
    static int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int V = adj.size();

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );

        boolean[] visited = new boolean[V];

        pq.add(new int[]{0, 0});

        int sum = 0;

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int weight = curr[0];
            int node = curr[1];

            if (visited[node]) {
                continue;
            }

            visited[node] = true;
            sum += weight;

            for (ArrayList<Integer> edge : adj.get(node)) {

                int adjNode = edge.get(0);
                int edgeWeight = edge.get(1);

                if (!visited[adjNode]) {
                    pq.add(new int[]{edgeWeight, adjNode});
                }
            }
        }

        return sum;
    }
}
