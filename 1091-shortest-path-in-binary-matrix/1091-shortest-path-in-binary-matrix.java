class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0)
            return -1;

        int dist = 1;
        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][n];

        q.offer(new int[] { 0, 0 });
        visited[0][0] = true;

        while (!q.isEmpty()) {
            int size = q.size();
            while (size > 0) {
                int[] cell = q.poll();

                int row = cell[0];
                int col = cell[1];

                if (row == n - 1 && col == n - 1)
                    return dist;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0)
                            continue;

                        int nr = row + dr;
                        int nc = col + dc;

                        if ((nr < 0) || (nc < 0) || (nr >= n) || (nc >= n) || (grid[nr][nc] != 0)
                                || (visited[nr][nc])) {
                            continue;
                        }

                        visited[nr][nc] = true;
                        q.offer(new int[] { nr, nc });
                    }
                }
                size--;
            }
            dist++;
        }
        return -1;
    }
}