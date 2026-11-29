class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, Integer> distances = new HashMap<>(); // distance from k
        for (int i = 1; i <= n; i++) distances.put(i, Integer.MAX_VALUE);

        Map<Integer, List<int[]>> adjList = new HashMap<>();
        for (int[] t: times) {
            adjList.computeIfAbsent(t[0], key -> new ArrayList<>()).add(new int[]{t[1], t[2]});
        }
 
        // {u, distanceToReachFromK}
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> {
            return Integer.compare(a[1], b[1]);
        });

        minHeap.offer(new int[]{k,0});
        distances.put(k,0);

        while(!minHeap.isEmpty()) {
            int[] node = minHeap.poll();
            int u = node[0];
            int d = node[1];
            if (distances.get(u) < d) continue; // lazyDeletion

            for (int[] neighbor: adjList.getOrDefault(u, new ArrayList<>())) {
                int v = neighbor[0];
                int w = neighbor[1];
                if (distances.get(v) > d + w) {
                    minHeap.offer(new int[]{v, d+w});
                    distances.put(v, d+w);
                }
            }
        }
        int max = 0;
        for (int v: distances.values()) {
            if (v == Integer.MAX_VALUE) return -1;
            max = Math.max(max, v);
        }
        return max;
    }
}