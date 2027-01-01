// 4 ms | 41.9 MB
class Solution {
    public int trailingZeroes(int n) {

        int count = 0;

        for (int i = 5; i <= n; i += 5) {

            int num = i;

            while (num % 5 == 0) {
                count++;
                num = num / 5;
            }
        }

        return count;
    }
}