class KthLargest {
    PriorityQueue<Integer> scores;
    int k;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        scores = new PriorityQueue<>();
        for (int n: nums) scores.offer(n);
        while(scores.size() > k) scores.poll();
    }
    
    public int add(int val) { 
        scores.offer(val);
        if (scores.size() > k) scores.poll();
        return scores.peek();
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */