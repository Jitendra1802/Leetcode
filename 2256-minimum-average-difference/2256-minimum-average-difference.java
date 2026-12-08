
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] avg = new long[n];

        long total = 0;
        for (int i = 0; i < n; i++) {
            total += nums[i];
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];

            long left = sum / (i + 1);
            long right = 0;

            if (i != n - 1) {
                right = (total - sum) / (n - i - 1);
            }

            avg[i] = Math.abs(left - right);
        }

        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (avg[i] < min) {
                min = avg[i];
                ans = i;
            }
        }

        return ans;
    }
}
