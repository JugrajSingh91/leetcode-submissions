class Solution {
    int[][] directions = new int[][]{{0,1},{0,-1},{1,0},{-1,0}};
    public int minArea(char[][] image, int x, int y) {
        int rows = image.length;
        int cols = image[0].length;
        int[] border = new int[4]; //{top, bottom, left, rigth
        border[0] = rows-1;
        border[1] = 0;
        border[2] = cols-1;
        border[3] = 0;
        dfs(x,y,image, border);
        int h = (border[1] - border[0]+1);
        int w = (border[3] - border[2]+1);
        return h*w;
    }

    void dfs(int r, int c, char[][] image, int[] border) {
        if (image[r][c] == '1') {
            updateBorder(r, c, border);
            image[r][c] = '0'; //submerge
        }

        for (int[] d: directions) {
            int newR = r + d[0];
            int newC = c + d[1];
            if (newR >= 0 && newR < image.length && newC >= 0 && newC < image[0].length && image[newR][newC] == '1'){
                dfs(newR, newC, image, border);
            }
        }
    }

    void updateBorder(int r, int c, int[] border) {
        //top
        if (r < border[0]) border[0] = r; 
        //bottom
        if (r > border[1]) border[1] = r;
        //left
        if (c < border[2]) border[2] = c;
        //right
        if (c > border[3]) border[3] = c;
    }
}
