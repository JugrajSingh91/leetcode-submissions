class Logger {

    Map<String, Integer> lastSeenAt;

    public Logger() {
        lastSeenAt = new HashMap<>();
    }

    // so dont keep cache older than message stays unique until t-10
    public boolean shouldPrintMessage(int timestamp, String message) {
        if (lastSeenAt.containsKey(message) && timestamp < lastSeenAt.get(message)+10) return false;
        lastSeenAt.put(message, timestamp); //update
        return true;
    }
}

/**
 * Your Logger object will be instantiated and called as such:
 * Logger obj = new Logger();
 * boolean param_1 = obj.shouldPrintMessage(timestamp,message);
 */