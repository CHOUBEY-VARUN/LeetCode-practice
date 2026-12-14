class Solution {
    public int shortestPath(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int[] target = { m - 1, n - 1 };
        boolean[][][] visited = new boolean[m][n][k + 1];
        Deque<int[]> q = new ArrayDeque<>();
        q.offerLast(new int[] { 0, 0, 0, 0 });
        visited[0][0][0] = true;

        while (!q.isEmpty()) {
            int size = q.size();
                int[] curr = q.pollFirst();
                int i = curr[0];
                int j = curr[1];
                int moves = curr[2];
                int obs = curr[3];
                if(i == m-1 && j == n-1)return moves;

                List<int[]> neighbours = getNeighbours(curr,m,n);
                for(int[] neighbour : neighbours){
                    int x = neighbour[0];
                    int y = neighbour[1];
                    int newObs = obs + grid[x][y];
                    if(newObs > k || visited[x][y][newObs])continue;

                    q.offerLast(new int[]{x,y,moves+1,newObs});
                    visited[x][y][newObs] = true;
                } 
        }
        return -1;
    }

    public List<int[]> getNeighbours(int[] curr,int m, int n){
        List<int[]> result = new ArrayList<>();
        int i = curr[0];
        int j = curr[1];

        if(i-1 >= 0){result.add(new int[]{i-1,j});}
        if(j-1 >= 0){result.add(new int[]{i,j-1});}
        if(i+1 < m){result.add(new int[]{i+1,j});}
        if(j+1 < n){result.add(new int[]{i,j+1});}

        return result;
    }
}