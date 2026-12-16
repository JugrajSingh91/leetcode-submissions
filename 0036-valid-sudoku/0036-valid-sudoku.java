class Solution {
    public boolean isValidSudoku(char[][] board) {
        // rows
        Set<Character>[] rows = new Set[9];
        // columns
        Set<Character>[] cols = new Set[9];
        // boxes
        Set<Character>[] boxes = new Set[9];

        for (int i = 0; i < 9; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char curr = board[r][c];
                if (curr == '.') continue;
                
                // check if curr is already present in row
                if (!rows[r].add(curr)) return false;

                // check if curr is already present in col
                if (!cols[c].add(curr)) return false;

                // check if curr is already present in box
                int boxIndex = r/3 * 3 + c/3;
                if (!boxes[boxIndex].add(curr)) return false;
            }
        }
        return true;
    }
}