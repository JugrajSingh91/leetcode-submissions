class Solution {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        Arrays.sort(logs, (a,b) -> {return Integer.compare(a[1], b[1]);});

        Integer[] queryIndex = new Integer[queries.length];
        for (int i = 0; i < queries.length; i++) queryIndex[i] = i;
        Arrays.sort(queryIndex, (a, b) -> {
            return Integer.compare(queries[a], queries[b]);
        } );

        int[] activeServers = new int[n+1];

        int active = 0;
        int left = 0;
        int right  = 0;

        int[] result = new int[queries.length];
        for (int idx: queryIndex) {
            int q = queries[idx];

            // extend window
            while(right < logs.length && logs[right][1] <= q) {
                int server = logs[right][0];
                if (activeServers[server] == 0) active++;
                activeServers[server]++;
                right++;
            }

            // contract window
            while(left < logs.length && logs[left][1] < q-x) {
                int server = logs[left][0];
                activeServers[server]--;
                if (activeServers[server] == 0) active--;
                left++;
            }
            result[idx] = n-active;
        }
        return result;
    }
}