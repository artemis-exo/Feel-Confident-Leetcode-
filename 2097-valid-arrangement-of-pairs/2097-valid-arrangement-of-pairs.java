class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> diff = new HashMap<>();

        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);

            diff.put(p[0], diff.getOrDefault(p[0], 0) + 1);
            diff.put(p[1], diff.getOrDefault(p[1], 0) - 1);
        }

        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : diff.entrySet()) {
            if (entry.getValue() == 1) {
                stack.push(entry.getKey());
                break;
            }
        }

        if (stack.isEmpty()) {
            stack.push(pairs[0][0]);
        }

        while (!stack.isEmpty()) {
            int cur = stack.peek();

            List<Integer> neighbors = adj.get(cur);

            if (neighbors == null || neighbors.isEmpty()) {
                path.add(cur);
                stack.pop();
            } else {
                int next = neighbors.remove(neighbors.size() - 1);
                stack.push(next);
            }
        }

        Collections.reverse(path);

        int[][] ans = new int[path.size() - 1][2];

        for (int i = 1; i < path.size(); i++) {
            ans[i - 1][0] = path.get(i - 1);
            ans[i - 1][1] = path.get(i);
        }

        return ans;
    }
}