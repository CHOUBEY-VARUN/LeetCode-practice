class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int fresh = 0;
        Deque<int[]> q = new ArrayDeque<>();

        for(int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){
                if(grid[i][j] == 2){
                    q.addLast(new int[]{i,j,0});
                }else if(grid[i][j] == 1){
                    fresh++;
                }else{continue;}
            }
        }

        int result = 0;
        
        while(!q.isEmpty()){
            int[] cell = q.pollFirst();
            int r = cell[0];
            int c = cell[1];
            int time = cell[2];

            int[][] directions ={{-1,0},{0,-1},{1,0},{0,1}};
            for(int[] dir : directions){
                int nr = r + dir[0];
                int nc = c + dir[1];
                if((nr<0)||(nc<0)||(nr>=rows)||(nc>=cols)||(grid[nr][nc]==0)||(grid[nr][nc]==2)){continue;}

                grid[nr][nc] = 2;
                q.addLast(new int[]{nr,nc,time+1});
                fresh--;
                result = Math.max(result,time+1);
            }
        }
        
        return fresh==0?result:-1;
    }
}