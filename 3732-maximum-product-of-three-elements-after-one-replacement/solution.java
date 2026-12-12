// 45 ms | 96.4 MB
class Solution {
    public long maxProduct(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            nums[i] = Math.abs(nums[i]);
        }

        Arrays.sort(nums);

        long first = nums[n - 1];
        long second = nums[n - 2];

        return first * second * 100000L;
    }
}