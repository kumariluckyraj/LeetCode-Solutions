class Solution {
    class Pair{
        int row;
        int col;
        int dist;

        public Pair(int row, int col, int dist){
            this.row = row;
            this.col = col;
            this.dist = dist;
        }
    }
    public int shortestPathBinaryMatrix(int[][] grid) {
       Queue<Pair> q = new LinkedList<>();
      
       int n = grid.length;
       int m = grid[0].length;
      if(grid[0][0] == 1 || grid[n-1][m-1] == 1){
    return -1;
}
 q.add(new Pair(0,0,1));
       grid[0][0]=1;
       int[][] dir = {{1,0},{0,1},{-1,0},{0,-1},{1,1},{-1,-1},{-1,1},{1,-1}};

       while(!q.isEmpty()){
        Pair curr = q.poll();
        
        int r = curr.row;
        int c = curr.col;
        int d = curr.dist;

        if(r==n-1 && c==m-1){
            return d;
        }

         for(int[] di: dir){
            int nr = r+di[0];
            int nc = c+di[1];
            if(nr>=0 && nr<n && nc>=0 && nc<m &&grid[nr][nc]==0){
                q.add(new Pair(nr,nc,d+1));
                grid[nr][nc]=1;
            }
         }

       }
       return -1;
    }

}