class Solution {
    int[][] directions = new int[][]{{0,1}, {0,-1}, {1,0}, {-1,0}};
    class Trie {
        String word;
        Map<Character, Trie> children;
        Trie() {
            children = new HashMap<>();
            word = null;
        }
    }
    public List<String> findWords(char[][] board, String[] words) {
        //create Trie with words
        Trie root = new Trie();
        for (String word: words) {
            Trie head = root;
            for (char c: word.toCharArray()) {
                if (!head.children.containsKey(c)) head.children.put(c, new Trie());
                head = head.children.get(c);
            }
            head.word = word;
        }
        //loop the boar
            // check if trie root childre match the [r][c]
                // call backtrack
        int rows = board.length;
        int cols = board[0].length;
        List<String> res = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                char curr = board[r][c];
                if (root.children.containsKey(curr)) {
                    backtrack(r, c, board, root.children.get(curr), res);
                }
            }
        }        
        return res;
    }

    void backtrack(int r, int c, char[][] board, Trie root, List<String> res) {
        char oldValue = board[r][c];
        board[r][c] = '#';

        if (root.word != null) {
            res.add(root.word);
            root.word = null; // mark word as null to avoid find it as a duplicate
        }

        for (int[] d: directions) {
            int nRow = r + d[0];
            int nCol = c + d[1];
            if (nRow >= 0 && nRow < board.length && nCol >=0 && nCol < board[0].length) {
                char curr = board[nRow][nCol];
                if (curr != '#' && root.children.containsKey(curr)) {
                    backtrack(nRow, nCol, board, root.children.get(curr), res);
                    board[nRow][nCol] = curr; // backtrack
                }
            }
        }
        board[r][c] = oldValue; // backtrack
    }
}