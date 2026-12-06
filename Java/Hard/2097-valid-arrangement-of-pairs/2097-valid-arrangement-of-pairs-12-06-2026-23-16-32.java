
class Solution {
    HashMap<Integer, ArrayList<Integer>> adj = new HashMap<>();
    ArrayList<Integer> ans = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        HashMap<Integer, Integer> indegree = new HashMap<>();
        HashMap<Integer, Integer> outdegree = new HashMap<>();

        for(int i = 0; i < pairs.length; i++) {

            int u = pairs[i][0];
            int v = pairs[i][1];

            adj.putIfAbsent(u, new ArrayList<>());
            adj.get(u).add(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        int src = pairs[0][0];

        for(int node : outdegree.keySet()) {

            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);

            if(out - in == 1) {
                src = node;
                break;
            }
        }

        dfs(src);

        Collections.reverse(ans);

        int[][] res = new int[pairs.length][2];

        for(int i = 0; i < pairs.length; i++) {
            res[i][0] = ans.get(i);
            res[i][1] = ans.get(i + 1);
        }

        return res;
    }

    void dfs(int node) {

        while(adj.containsKey(node) && !adj.get(node).isEmpty()) {

            int next = adj.get(node).remove(adj.get(node).size() - 1);

            dfs(next);
        }

        ans.add(node);
    }
}
