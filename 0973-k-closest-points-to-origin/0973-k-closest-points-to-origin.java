class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> {
            return Integer.compare(b[2], a[2]);
        });

        for (int[] point: points) {
            int d = point[0]*point[0] + point[1]*point[1];
            maxHeap.offer(new int[]{point[0], point[1], d});
            if (maxHeap.size() > k) maxHeap.poll();
        }

        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            int[] curr = maxHeap.poll();
            result[i] = new int[]{curr[0], curr[1]};
        }
        return result;
    }
}