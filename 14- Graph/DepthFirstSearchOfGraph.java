
class Solution {
    boolean[] visited;
    ArrayList<Integer> list = new ArrayList<>();

    public void helper(ArrayList<ArrayList<Integer>> adj, int node) {
        visited[node] = true;
        list.add(node);

        for (Integer i : adj.get(node)) {
            if (!visited[i])
                helper(adj, i);
        }
    }

    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        visited = new boolean[adj.size()];

        for (int i = 0; i < visited.length; i++) {
            visited[i] = false;
        }

        helper(adj, 0);
        return list;
    }
}
