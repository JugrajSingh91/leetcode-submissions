class Solution {
    public int minMeetingRooms(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> {
            return Integer.compare(a[0], b[0]);
        });
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> {
            return Integer.compare(a[1], b[1]);
        });
        
        int rooms = 0;
        int max = 0;
        for (int[] interval: intervals) {
            int startTime = interval[0];
            int endTime = interval[1];
            while (!minHeap.isEmpty() && minHeap.peek()[1] <= startTime) {
                rooms--;
                minHeap.poll();
            }
            rooms++;
            minHeap.offer(interval);
            max = Math.max(rooms, max);
            
        }
        return max;
    }
}