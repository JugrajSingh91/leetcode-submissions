class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        int[][] jobs = new int[n][3];
        for (int i = 0; i < n; i++) {
            jobs[i] = new int[]{startTime[i], endTime[i], profit[i]};
        }
        Arrays.sort(jobs, (a, b) -> {
            if (a[0] == b[0]) return Integer.compare(b[2], a[2]);
            return Integer.compare(a[0], b[0]);
        });
        // pick jobs which dont overlap so that max profit is obtained
        return dfs(jobs, 0, new HashMap<>());
    }

    int dfs(int[][] jobs, int i, Map<Integer, Integer> memo) {
        if (i == jobs.length) return 0;

        if (memo.containsKey(i)) return memo.get(i);

        // skip job
        int skip =  dfs(jobs, i+1, memo);

        // take job//
        int next = findNextJobIndex(jobs, jobs[i][1]);
        int take = jobs[i][2] + dfs(jobs, next, memo);
        
        int res = Math.max(skip, take);
        memo.put(i, res);
        return res;
    }

    // find job whose startTime >= i
    int findNextJobIndex(int[][] jobs, int target) {
        int l = 0;
        int r = jobs.length;
        
        //[2, 5, 7, 9, 10] target 8
        //          l/m  r
        while(l < r) {
            int mid = l + (r-l)/2;
            if ( jobs[mid][0] < target) {
                l = mid+1;
            } else {
                r = mid;
            }
            // if no job start matches with mid, we want the one greater than mid
        }
        return r;
    }
}