
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int n = numCourses;
        int count = 0;

        ArrayList<ArrayList<Integer>> lst = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            lst.add(new ArrayList<>());
        }

        int[] indegree = new int[n];

        for(int i = 0; i < prerequisites.length; i++) {
            int a = prerequisites[i][0];
            int b = prerequisites[i][1];

            lst.get(b).add(a);
            indegree[a]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < n; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        int[] ans = new int[n];

        while(!q.isEmpty()) {
            int curr = q.poll();

            ans[count] = curr;
            count++;

            for(int adj : lst.get(curr)) {
                indegree[adj]--;

                if(indegree[adj] == 0) {
                    q.add(adj);
                }
            }
        }

        if(count == n) {
            return ans;
        }

        return new int[0];
    }
}
