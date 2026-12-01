class Solution {
    public String applySubstitutions(List<List<String>> replacements, String text) {
        Map<String, String> map = new HashMap<>();
        Map<String, String> resolved = new HashMap<>();
        
        for (List<String> pair: replacements) map.put(pair.get(0), pair.get(1));
        
        for(String key: map.keySet()) {
            resolve(key, map, resolved);
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char curr = text.charAt(i);
            if (curr == '%') {
                String keyToReplace = String.valueOf(text.charAt(i+1));
                sb.append(resolved.get(keyToReplace));
                i+=2;
            } else {
                sb.append(curr);
            }
        }
        return sb.toString();
    }

    String resolve(String key, Map<String, String> map, Map<String, String> resolved ) {
        if (resolved.containsKey(key)) return resolved.get(key); // thanks memoization

        String val = map.get(key);

        // no resolution needed
        if (!val.contains("%")) {
            resolved.put(key, val);
            return val;
        }

        // resolve
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < val.length(); i++) {
            char curr = val.charAt(i);
            if (curr == '%') {
                String keyToReplace = String.valueOf(val.charAt(i+1));
                sb.append(resolve(keyToReplace, map, resolved));
                i += 2;
            } else {
                sb.append(curr);
            }
        }
        String res = sb.toString();
        resolved.put(key, res); //memoization!
        return res;
    }
}