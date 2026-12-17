class Solution {
    public int minStartValue(int[] nums) {
        int currSum = nums[0];
        int min = currSum;
        for (int i = 1; i < nums.length; i++) {
            currSum += nums[i];
            min = Math.min(min, currSum);
        }

        return min < 0 ? Math.abs(min) +1 : 1;
    }
}