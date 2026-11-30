
class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
      ArrayList<ArrayList<Integer>> rev = new ArrayList<>();
int n = graph.length;
int[] indegree = new int[n];

for(int i=0; i<n; i++){
    rev.add(new ArrayList<>());
}
      for(int i=0; i<n; i++ ){
        for(int j=0; j<graph[i].length; j++){
            int node = graph[i][j];
            rev.get(node).add(i);
            indegree[i]++;

        }
      }
ArrayList<Integer> ans = new ArrayList<>();
      Queue<Integer> q = new LinkedList<>();
      for(int i=0; i<n; i++){
        if(indegree[i]==0){
            q.add(i);
        }
      }
            while(!q.isEmpty()){
                int curr = q.poll();
              ans.add(curr);
                for(int adj: rev.get(curr)){
                    indegree[adj]--;

                    if(indegree[adj]==0){
                        q.add(adj);
                    }
                }
            }
        
      Collections.sort(ans);
      return ans;
    }
}
