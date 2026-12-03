// 35 ms | 76.5 MB
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
                for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemDegree = new int[n];
        int[] groupDegree = new int[m];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph.get(prev).add(i);
                itemDegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupDegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topologicalSort(
                itemGraph, itemDegree, n);

        List<Integer> groupOrder = topologicalSort(
                groupGraph, groupDegree, m);

        // Check for circular dependencies
        if (itemOrder.size() != n || groupOrder.size() != m) {
            return new int[0];
        }

        Map<Integer, List<Integer>> groupedItems = new HashMap<>();

        for (int item : itemOrder) {
            groupedItems.putIfAbsent(group[item], new ArrayList<>());
            groupedItems.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            if (groupedItems.containsKey(g)) {
                for (int item : groupedItems.get(g)) {
                    result[index++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topologicalSort(
            List<List<Integer>> graph, int[] degree, int size) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (degree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int current = queue.poll();
            order.add(current);

            for (int next : graph.get(current)) {
                degree[next]--;

                if (degree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}