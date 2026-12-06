// 149 ms | 236.6 MB
class Solution {
    public int[][] validArrangement(int[][] pairs) {

        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        HashMap<Integer, Integer> degree = new HashMap<>();

        for (int[] pair : pairs) {
            int start = pair[0];
            int end = pair[1];

            graph.computeIfAbsent(start, k -> new ArrayList<>()).add(end);

            degree.put(start, degree.getOrDefault(start, 0) + 1);
            degree.put(end, degree.getOrDefault(end, 0) - 1);
        }

        int startNode = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                startNode = node;
                break;
            }
        }

        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();

        stack.push(startNode);

        while (!stack.isEmpty()) {
            int current = stack.peek();

            List<Integer> neighbours = graph.get(current);

            if (neighbours != null && !neighbours.isEmpty()) {
                int next = neighbours.remove(neighbours.size() - 1);
                stack.push(next);
            } else {
                path.add(stack.pop());
            }
        }

        Collections.reverse(path);

        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}