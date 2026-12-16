class Solution {
    public void solveSudoku(char[][] board) {
        helper(board, 0, 0);
    }

    boolean helper(char[][] board, int r, int c) {
        if (c == 9) {
            r += 1;
            c = 0; 
        }
        if (r == 9) return true;
        
        if (board[r][c] != '.') return  helper(board, r, c+1);

        for (int i = 1 ; i <= 9; i++) {
            char curr = (char) (i + '0');
            if (valid(board, r, c, curr)) {
                board[r][c] = curr;
                if (helper(board, r, c+1)) return true;
                board[r][c] = '.'; //backtrack
            }
        }
        return false;
    }

    boolean valid(char[][] board, int r, int c, char curr) {
        for (int i = 0; i < 9; i++) {
            if (board[r][i] == curr) return false;
            if (board[i][c] == curr) return false;  
        }

        int boxIndex = r/3 * 3 + c/3;
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++){
                int bIndex = row/3 *3 + col/3;
                if (bIndex == boxIndex) {
                    if (board[row][col] == curr) return false;
                }
            }
            
        }
        return true;
    }
}