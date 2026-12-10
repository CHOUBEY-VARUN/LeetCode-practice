class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0)
            return -1;

        Queue<int[]> q = new ArrayDeque<>();

        q.offer(new int[] { 0, 0, 1 });
        grid[0][0] = 1;

        while (!q.isEmpty()) {
            int[] cell = q.poll();
            int r = cell[0];
            int c = cell[1];
            int dist = cell[2];

            if((r == n-1)&&(c==n-1))return dist;

            for(int dr = -1; dr <= 1; dr++){
                for(int dc = -1; dc <= 1; dc++){
                    int nr = r + dr;
                    int nc = c + dc;

                    if((nr<0)||(nr>=n)||(nc<0)||(nc>=n)||(grid[nr][nc]!=0))continue;
                    q.offer(new int[]{nr,nc,dist+1});
                    grid[nr][nc] = 1;
                }
            }
        }
        return -1;
    }
}