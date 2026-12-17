class KthLargest {
    List<Integer> scores;
    int k;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        scores = new ArrayList<>();
        for (int n: nums) scores.add(n);
        scores.sort(Collections.reverseOrder());
        while(scores.size() > k) scores.removeLast();
    }
    
    public int add(int val) { 
        scores.add(val);
        scores.sort(Collections.reverseOrder());
        if (scores.size() > k) scores.removeLast();
        return scores.getLast();
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */