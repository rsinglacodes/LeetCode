class Solution {

    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m = grid[0].length;
        boolean visited[][] = new boolean[n][m];
        
        Queue<int[]> q = new LinkedList<>();
        int fresh =0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] ==2){
                    q.add(new int[]{i,j,0});
                }

                if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        int ans=0;
        while(!q.isEmpty()){
            int curr[] = q.poll();

            int i=curr[0];
            int j=curr[1];
            int time=curr[2];

            ans = Math.max(ans,time);

            if(i-1>=0 && grid[i-1][j] ==1 && !visited[i-1][j] ){
                q.add(new int[]{i-1,j,time+1});
                fresh--;
                visited[i-1][j]=true;
            }
            if(i+1<n && grid[i+1][j] ==1 && !visited[i+1][j] ){
                q.add(new int[]{i+1,j,time+1});
                fresh--;
                visited[i+1][j]=true;
            }
            if(j-1>=0 && grid[i][j-1] ==1 && !visited[i][j-1] ){
                q.add(new int[]{i,j-1,time+1});
                fresh--;
                visited[i][j-1]=true;
            }
            if(j+1<m && grid[i][j+1] ==1 && !visited[i][j+1] ){
                q.add(new int[]{i,j+1,time+1});
                fresh--;
                visited[i][j+1]=true;
            }
        }
        if(fresh>0) return -1;

        return ans;

    }
}