class Solution {
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        return dfs(0, 0, coins, amount, new HashMap<>());
    }

    int  dfs(int i, int sum, int[] coins, int target, Map<String, Integer> memo) {
        if (sum == target) return 1;
        if (sum > target) return 0;
        if (i == coins.length) return 0;

        String key = i+","+sum;
        if (memo.containsKey(key)) return memo.get(key);
        // take the coin
        int take = dfs(i, sum + coins[i], coins, target, memo);

        // skip the coin (since i already took enough of this coin, i actuall skip it if previous coin is same)
        int skip = dfs(i+1, sum,  coins, target, memo);
        //returm Math.max(take, skip);
        int res = take + skip;
        memo.put(key, res);
        return res;
    }
}