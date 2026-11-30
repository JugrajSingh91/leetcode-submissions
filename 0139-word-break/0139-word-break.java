class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        return dfs(s, 0, 0, new HashSet<>(wordDict), new HashMap<>());
    }

    boolean dfs(String s, int l, int r, Set<String> words, Map<String, Boolean> memo) {
        if (r == s.length()) return false;

        String key = l+","+r;
        if (memo.containsKey(key)) return memo.get(key);

        String word = s.substring(l, r+1);
        if (r == s.length()-1 && words.contains(word)) return true;
        // take the word
        boolean res = false;
        if (words.contains(word)) {
            boolean take = dfs(s, r+1, r+1, words, memo);
            boolean keepExtending = dfs(s, l, r+1, words, memo);
            res = take || keepExtending;
        } else {
            res = dfs(s, l, r+1, words, memo);
        }
        memo.put(key, res);
        return res;
        // keep extending
    }
}