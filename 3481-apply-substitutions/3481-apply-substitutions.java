class Solution {
    public String applySubstitutions(List<List<String>> replacements, String text) {
        Map<String, List<String>> adjList = new HashMap<>();
        Map<String, String> replace = new HashMap<>();
        Map<String, Integer> indegrees = new HashMap<>();
        Queue<String> q = new LinkedList<>();
        List<String> order = new ArrayList<>();

        for (List<String> pair: replacements) {
            String Y = pair.get(0);
            String value = pair.get(1);
            replace.put(Y, value);
            // find keys
            for (int i = 0; i +2 < value.length(); i++) {
                if (value.charAt(i) == '%'){
                    String X = String.valueOf(value.charAt(i+1));
                    adjList.computeIfAbsent(X, k -> new ArrayList<>()).add(Y);
                    i+=2;
                }
            }
        }

        for (List<String> valueList: adjList.values()) {
            for (String Y: valueList) indegrees.put(Y, indegrees.getOrDefault(Y, 0) +1);
        }

        for (String key: adjList.keySet()) if (indegrees.getOrDefault(key, 0) == 0) q.offer(key);

        while(!q.isEmpty()) {
            String node = q.poll();
            order.add(node);
            for (String neighbor: adjList.getOrDefault(node, new ArrayList<>())) {
                indegrees.put(neighbor, indegrees.get(neighbor) -1);
                if (indegrees.get(neighbor) == 0) q.offer(neighbor);
            }
        }

        // update replace map
        for (String key: order) {
            String value = replace.get(key);
            StringBuilder sb = new StringBuilder();

            //expand
            for (int i = 0; i< value.length(); i++) {
                if (value.charAt(i) == '%') {
                    String keyToReplace = String.valueOf(value.charAt(i+1));
                    sb.append(replace.get(keyToReplace));
                    i+=2;
                } else {
                    sb.append(value.charAt(i));
                }
            }
            replace.put(key, sb.toString());
        }

        StringBuilder res = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == '%') {
                String keyToReplace = String.valueOf(text.charAt(i+1));
                res.append(replace.get(keyToReplace));
                i+=2;
            } else {
                res.append(text.charAt(i));
            }
        }
        return res.toString();
    }
}