class Solution {
    public int getLastMoment(int n, int[] left, int[] right) {
        //so ant {2, 1} is facing right at posotion 2
        //ant {2 -1} is facing left at position two
        //Map<Integer, List<Integer>> antPositions = new HashMap<>();

        // return t when antPositions is empty
        //for (int position: left) antPositions.computeIfAbsent(position, k -> new ArrayList<>()).add(-1));

        //for (int position: right) antPositions.computeIfAbsent(position, k -> new ArrayList<>()).add(1));

        // purge ants at position 0 and position n-1
        //antPositions.remove(0);
        //antPositions.remove(n-1);

        //int t = 0;
        //while(!antPositions.isEmpty()) {
        //    for (Map.Entry<Integer, List<Integer>> e: antPositions.entrySet()) {

        //    }
        //}

        int result = 0;
        for (int p: left) result = Math.max(result, p);
        for (int p: right) result = Math.max(result, n-p);

        return result;
    }
}