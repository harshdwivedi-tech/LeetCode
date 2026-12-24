// 0 ms | 41.6 MB
class Solution {
    public int bulbSwitch(int n) {
        int count = 0;

        for (int i = 1; (long) i * i <= n; i++) {
            count++;
        }

        return count;
    }
}