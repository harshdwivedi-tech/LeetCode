// 0 ms | 42.8 MB
class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        Queue<String> queue = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();

        queue.offer(startGene);
        visited.add(startGene);
        int mutations = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String current = queue.poll();

                if (current.equals(endGene)) {
                    return mutations;
                }

                for (String gene : bank) {
                    if (!visited.contains(gene) && isValid(current, gene)) {
                        queue.offer(gene);
                        visited.add(gene);
                    }
                }
            }

            mutations++;
        }

        return -1;
    }

    private boolean isValid(String first, String second) {
        int count = 0;

        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) {
                count++;
            }
        }
        return count == 1;
    }
}