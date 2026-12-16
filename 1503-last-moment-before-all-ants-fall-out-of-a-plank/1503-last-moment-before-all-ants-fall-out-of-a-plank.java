class Solution {
    public int getLastMoment(int n, int[] left, int[] right) {
        int result = 0;
        for (int p: left) result = Math.max(result, p);
        for (int p: right) result = Math.max(result, n-p);

        return result;
    }
}