// 122 ms | 132.5 MB
class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        int[][] projects = new int[n][2];

        for (int i = 0; i < n; i++) {
            projects[i][0] = capital[i];
            projects[i][1] = profits[i];
        }

        Arrays.sort(projects, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> available =
                new PriorityQueue<>(Collections.reverseOrder());

        int index = 0;

        for (int i = 0; i < k; i++) {

            while (index < n && projects[index][0] <= w) {
                available.add(projects[index][1]);
                index++;
            }

            if (available.isEmpty()) {
                break;
            }

            int profit = available.poll();
            w = w + profit;
        }

        return w;
    }
}