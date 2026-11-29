class Solution {
    record NProb(int n, double p) {}
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        // nodes [0, n-1]
        // start and end
        // max probablity meaning max product of edges
        Map<Integer, Double> prob = new HashMap<>();
        for (int i = 0; i < n; i++) {
            prob.put(i, 0.0);
        }

        Map<Integer, List<NProb>> adjList = new HashMap<>();
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double p = succProb[i];
            adjList.computeIfAbsent(u, k -> new ArrayList<>()).add(new NProb(v, p));
            adjList.computeIfAbsent(v, k -> new ArrayList<>()).add(new NProb(u, p));
        }

        PriorityQueue<NProb> maxHeap = new PriorityQueue<>((a, b) -> {
            return Double.compare(b.p, a.p);
        });

        maxHeap.offer(new NProb(start_node, 1.0));
        prob.put(start_node, 1.0);

        while(!maxHeap.isEmpty()) {
            NProb node = maxHeap.poll();
            int u = node.n;
            double p = node.p;

            if (prob.get(u) > p) continue; //lazy deletion

            for (NProb neighbor: adjList.getOrDefault(u, Collections.emptyList())) {
                int v = neighbor.n;
                double pp = neighbor.p;

                if (prob.get(v) < p*pp) {
                    maxHeap.offer(new NProb(v, p*pp));
                    prob.put(v, p*pp);
                }
            }
        }

        return prob.get(end_node) == 0.0 ? 0 : prob.get(end_node);
    }
}