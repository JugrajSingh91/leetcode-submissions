class Solution {
    private int[][] directions = new int[][]{{1,0}, {-1,0}, {0,1}, {0,-1}};
    public int closedIsland(int[][] grid) {
        // scan grid
        // dfs from 0 and submerge. how do we know if they touched water?
        // and how do we know if they did not
        
        // dfs from the edes first and submerge everything
        // and then dfs the inner grid and count number of islands.
        int rows = grid.length;
        int cols = grid[0].length;
        
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (r == 0 || r == rows-1 || c == 0 || c == cols-1) {
                    if (grid[r][c] == 0) dfs(r, c, grid);
                }
            }
        }
        int islands = 0;
        for (int r = 0; r < rows-1; r++) {
            for (int c = 0; c < cols; c++) {
                if (r != 0 && r != rows-1 && c != 0 && c != cols-1) {
                    if (grid[r][c] == 0) {
                        dfs(r, c, grid);
                        islands++;
                    }
                }
            }
        }
        return islands;
    }

    void dfs(int r, int c, int[][] grid) {
        grid[r][c] = 1;
        for (int[] d: directions) {
            int nRow = r+d[0];
            int nCol = c+d[1];
            if (nRow >= 0  && nRow < grid.length && nCol > 0 && nCol < grid[0].length && grid[nRow][nCol] == 0) {
                dfs(nRow, nCol, grid);
            }
        }
        return;
    }
}
