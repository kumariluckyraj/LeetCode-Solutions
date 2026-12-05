
class Solution {
    class Pair {
        int row;
        int col;
        int eff;

        public Pair(int row, int col, int eff) {
            this.row = row;
            this.col = col;
            this.eff = eff;
        }
    }

    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
     PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->a.eff-b.eff);
     int[][] dist = new int[n][m];
     for(int i = 0; i < n; i++) {
            Arrays.fill(dist[i], (int)1e9);
        }
     pq.add(new Pair(0,0,0));
     dist[0][0]=0;
     int[][] dir = {{0,1},{1,0},{-1,0},{0,-1}};

     while(!pq.isEmpty()){
        Pair curr = pq.poll();
        
        int r = curr.row;
        int c = curr.col;
        int e = curr.eff;

        if(r == n-1 && c == m-1){
            return e;
        }

        for(int[] di: dir){
            int nr = r+di[0];
            int nc = c+di[1];
           
            if(nr>=0 && nr<n && nc>=0 && nc<m ){
                int diff = Math.abs(heights[r][c]-heights[nr][nc]);
               int ne = Math.max(diff, e);
               if(ne<dist[nr][nc]){
                pq.add(new Pair(nr, nc, ne));
                dist[nr][nc] = ne;
               }

            }
        }

     }
return 0;
       
    }
}
