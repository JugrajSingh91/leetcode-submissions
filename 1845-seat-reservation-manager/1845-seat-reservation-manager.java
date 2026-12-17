class SeatManager {

    // Heap free seats 
    // Heap reserved
    PriorityQueue<Integer> available;
    int nextSeat = 1;

    public SeatManager(int n) {
        available =  new PriorityQueue<>();
        //for (int i = 1; i <= n; i++) available.offer(i); 
    }
    
    // Fetches the smallest-numbered unreserved seat, reserves it, and returns its number.
    public int reserve() { // guaranteed that at least one free seat is there
        if (!available.isEmpty()) return available.poll();
        int ans = nextSeat;
        nextSeat++;
        return ans;
    }
    
    // Unreserves the seat with the given seatNumber
    public void unreserve(int seatNumber) { //guaranteed that seat exists and is reserved
        available.offer(seatNumber);
    }
}

/**
 * Your SeatManager object will be instantiated and called as such:
 * SeatManager obj = new SeatManager(n);
 * int param_1 = obj.reserve();
 * obj.unreserve(seatNumber);
 */