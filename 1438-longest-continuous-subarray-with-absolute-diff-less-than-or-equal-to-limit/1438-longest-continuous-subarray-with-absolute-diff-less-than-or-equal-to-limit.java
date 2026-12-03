class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> decreasing = new ArrayDeque<>();
        Deque<Integer> increasing = new ArrayDeque<>();
        int l = 0; 
        int max = 0;
        for (int r = 0; r < nums.length; r++) {
            // add curr element to  both dqs
            int curr = nums[r];
            while(!decreasing.isEmpty() && decreasing.peekLast() < curr) decreasing.pollLast();
            decreasing.offerLast(curr);

            while(!increasing.isEmpty() && increasing.peekLast() > curr) increasing.pollLast();
            increasing.offerLast(curr);

            // fix window size until diff > limit
            while(decreasing.peekFirst() - increasing.peekFirst() > limit) {
                int leftElement = nums[l];
                if (decreasing.peekFirst() == leftElement) decreasing.pollFirst();
                if (increasing.peekFirst() == leftElement) increasing.pollFirst();
                l++;
            }
            max = Math.max(max, r-l+1);
        }
        return max;
    }
}