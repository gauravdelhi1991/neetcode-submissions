class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<int[]> nodes = new ArrayList<>(position.length);

        for (int i = 0; i < position.length; i++) {
            nodes.add(new int[]{position[i], speed[i]});
        }

        Collections.sort(nodes, (a, b) -> -1*Integer.compare(a[0], b[0]));

        Deque<Double> stack = new ArrayDeque<>();

        for (int[] node : nodes) {
            int pos = node[0];
            int s = node[1];
            double time = ((double) (target-pos))/s;
            if (stack.isEmpty() || time > stack.peekFirst()) {
                stack.offerFirst(time);
            }
        }

        return stack.size();

    }
}
