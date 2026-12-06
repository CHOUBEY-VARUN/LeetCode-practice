class Solution {
    public int numIslands(char[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int islands = 0;

        for(int i = 0; i<grid.length; i++){
            for(int j = 0; j<grid[0].length; j++){
                if(grid[i][j] == '1' && !visited[i][j]){
                    visit(grid,visited,i,j);
                    islands++;
                }
            }
        }
        return islands;
    }

    public void visit(char[][] grid, boolean[][] visited, int i, int j){
        if((i<0)||(j<0)||(i>=grid.length)||(j>=grid[0].length)||(visited[i][j])||(grid[i][j] == '0')){
            return;
        }

        visited[i][j] = true;

        visit(grid,visited,i+1,j);
        visit(grid,visited,i-1,j);
        visit(grid,visited,i,j+1);
        visit(grid,visited,i,j-1);

        return;
    }
}