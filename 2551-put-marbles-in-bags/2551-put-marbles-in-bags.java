class Solution {
    public long putMarbles(int[] weights, int k) {
        // weight array needs k-1 cuts 
        // each cut is a pair of weights 
        // these pairs contribute to the score + weight of both edges
        // find max sum of k-1 pairs and min sum of k-1 pairs

        int n = weights.length;
        long baseScore = (long) weights[0] + weights[n-1];

        long[] pairs = new long[n-1];
        for (int i = 0; i < n-1; i++) pairs[i] = (long) weights[i] + weights[i+1];

        Arrays.sort(pairs);

        long maxPairSum = 0;
        long minPairSum = 0;
        for (int i = 0; i < k-1; i++) { // pick k-1 pairs [0, k-1]
            minPairSum += pairs[i];
            maxPairSum += pairs[n-1-1-i];
        }

        return (baseScore+maxPairSum) - (baseScore+minPairSum);
    }
}