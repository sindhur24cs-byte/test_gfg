
class Solution {

    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            ans.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {

            boolean[] visited = new boolean[V];

            dfs(i, i, adj, visited, ans);
        }

        return ans;
    }

    public void dfs(int start, int node,
                    ArrayList<ArrayList<Integer>> adj,
                    boolean[] visited,
                    ArrayList<ArrayList<Integer>> ans) {

        visited[node] = true;

        for (int next : adj.get(node)) {

            if (!visited[next]) {

                ans.get(next).add(start);

                dfs(start, next, adj, visited, ans);
            }
        }
    }
}
