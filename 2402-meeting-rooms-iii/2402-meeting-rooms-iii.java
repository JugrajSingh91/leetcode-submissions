class Solution {
    public int mostBooked(int n, int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> {
            return Integer.compare(a[0], b[0]);
        });

        PriorityQueue<Integer> roomsAvailable = new PriorityQueue<>();
        for (int i = 0; i < n; i++) roomsAvailable.offer(i);

        PriorityQueue<long[]> meetingsInProgress = new PriorityQueue<>((a, b) -> {
            if (a[1] == b[1]) return Long.compare(a[2], b[2]); // if two meetings end at the same time, we prefer lower room number
            return Long.compare(a[1], b[1]); // we give it the rooom number too
        });

        int[] meetingRoomUse = new int[n];

        int nextRoom = 0;
        for (int[] meeting: meetings) { 
            long start = meeting[0];
            long end = meeting[1];
            while(!meetingsInProgress.isEmpty() && meetingsInProgress.peek()[1] <= start) {
                roomsAvailable.offer((int) meetingsInProgress.poll()[2]); // drain all rooms
            }

            if (roomsAvailable.isEmpty()) {
                //delay meeting 
                    long[] freed = meetingsInProgress.poll();
                    long duration = end-start;
                    start = freed[1];
                    end = start+ duration;
                    nextRoom = (int) freed[2];
            } else {
                nextRoom = roomsAvailable.poll();
            }
            meetingRoomUse[nextRoom]++;
            meetingsInProgress.offer(new long[]{start, end, nextRoom});
        }
        int res = 0;
        int max = 0;    
        for (int i = 0; i < n; i++) {
            if (meetingRoomUse[i] > max) {
                res = i;
                max = meetingRoomUse[i];
            }
        }
        return res;
    }   
}