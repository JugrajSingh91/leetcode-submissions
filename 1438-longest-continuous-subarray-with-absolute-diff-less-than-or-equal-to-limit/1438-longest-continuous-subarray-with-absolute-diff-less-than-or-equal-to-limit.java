class Solution {
    public int longestSubarray(int[] nums, int limit) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> {
            return Integer.compare(b[1], a[1]);
        });
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> {
            return Integer.compare(a[1], b[1]);
        });

        int l = 0;
        int max = 0;
        for (int r = 0; r < nums.length; r++) {
            maxHeap.offer(new int[]{r, nums[r]});
            minHeap.offer(new int[]{r, nums[r]});
            // lazy delete from both min and max heaps
            updateHeap(minHeap, l);
            updateHeap(maxHeap, l);

            while(maxHeap.peek()[1] - minHeap.peek()[1] > limit) {
                l++;
                updateHeap(minHeap, l);
                updateHeap(maxHeap, l);
            }
            max = Math.max(max, r - l + 1);
        }
        return max;
    }
    void updateHeap(PriorityQueue<int[]> q, int l) {
        while(q.peek()[0] < l) q.poll();
    }
}