public class ZigzagIterator {
    // [vector, element] 
    Queue<int[]> q = new ArrayDeque<>();

    List<List<Integer>> vectors = new ArrayList<>();

    public ZigzagIterator(List<Integer> v1, List<Integer> v2) {
        vectors.add(v1);
        vectors.add(v2);

        // add pointers to q if vector size > 0
        for (int i = 0; i < vectors.size(); i++) {
            if (vectors.get(i).size() > 0) q.offer(new int[]{i,0});
        }
    }

    public int next() {
        if (q.isEmpty()) throw new IllegalArgumentException();

        int[] pointer = q.poll();
        int vIndex = pointer[0]; // vector index
        int eIndex = pointer[1]; // element index

        int result = vectors.get(vIndex).get(eIndex);

        eIndex++;
        //if curr vector has more elements left, add the the next pointer in q
        if (eIndex < vectors.get(vIndex).size()) q.offer(new int[]{vIndex, eIndex});

        return result;
    }

    public boolean hasNext() {
        return !q.isEmpty();
    }
}

/**
 * Your ZigzagIterator object will be instantiated and called as such:
 * ZigzagIterator i = new ZigzagIterator(v1, v2);
 * while (i.hasNext()) v[f()] = i.next();
 */