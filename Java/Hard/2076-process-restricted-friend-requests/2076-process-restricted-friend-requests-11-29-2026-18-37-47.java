class Solution {

    public int find(int x, int[] parent) {
        if (parent[x] == x) {
            return x;
        }

        return parent[x] = find(parent[x], parent);
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u, parent);
            int pv = find(v, parent);

            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean flag = true;

            for (int j = 0; j < restrictions.length; j++) {

                int x = restrictions[j][0];
                int y = restrictions[j][1];

                int px = find(x, parent);
                int py = find(y, parent);

                if ((pu == px && pv == py) || (pu == py && pv == px)) {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                parent[pu] = pv;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}