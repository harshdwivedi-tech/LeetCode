// 13 ms | 191.3 MB
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        boolean[] visible = new boolean[n];
        int coverage = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage > 0) {
                visible[i] = true;
            }
        }

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visible[i]) {
                count++;

                int position = Math.min(i + 1, n - 1);

                int left = Math.max(0, position - 1);
                int right = Math.min(n - 1, position + 1);

                for (int j = left; j <= right; j++) {
                    visible[j] = true;
                }
            }
        }

        return count;
    }
}