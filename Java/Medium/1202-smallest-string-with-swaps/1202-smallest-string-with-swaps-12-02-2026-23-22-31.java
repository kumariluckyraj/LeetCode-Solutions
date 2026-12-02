class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        int[] parent = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Union all connected indices
        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);

            union(u, v, parent, rank);
        }

        // Store characters of each component
        HashMap<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i, parent);

            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).add(s.charAt(i));
        }

        // Build the smallest string
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i, parent);

            ans.append(map.get(root).poll());
        }

        return ans.toString();
    }

    public int find(int x, int[] parent) {
        if (parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }
        return parent[x];
    }

    public void union(int u, int v, int[] parent, int[] rank) {
        int pu = find(u, parent);
        int pv = find(v, parent);

        if (pu == pv) {
            return;
        }

        if (rank[pu] < rank[pv]) {
            parent[pu] = pv;
        } 
        else if (rank[pu] > rank[pv]) {
            parent[pv] = pu;
        } 
        else {
            parent[pv] = pu;
            rank[pu]++;
        }
    }
}