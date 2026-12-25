class Solution {
    Random r = new Random();

    // prefixSum
    int[] wSum;  

    public Solution(int[] w) {
        wSum = new int[w.length];
        wSum[0] = w[0];
        for (int i = 1; i < w.length; i++) {
            wSum[i] = w[i] + wSum[i-1];
        }
    }
    
    // generate a random number from 1 to total sum
    // and find the index in prefix Sum where the random number would land
    // use binary search to find it faster
    // finding the insert position
    // e.g in a prefixSum arr [5, 10, 35, 56]

    // placing 9 would be choosing the index of 10 i.e. 1  
    public int pickIndex() {
        int len = wSum.length;
        int index = r.nextInt(wSum[len-1]) + 1;

        int l = 0; 
        int r = len-1;

        while(l < r) {
            int mid = l + (r - l)/2;
            // including mid here as it might be the answer if there is no exact match
            if (wSum[mid] >= index) {
                r = mid;
            } else { // excluding this as target index is greater than the mid
                l = mid + 1;
            }
        }
        return l;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(w);
 * int param_1 = obj.pickIndex();
 */