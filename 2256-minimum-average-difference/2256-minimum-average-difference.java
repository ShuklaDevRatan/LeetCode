class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDifference = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < n; i++) {

            prefixSum += nums[i];

            // Left average
            long leftAvg = prefixSum / (i + 1);

            // Right average
            long rightAvg = 0;

            if (i != n - 1) {
                long rightSum = totalSum - prefixSum;
                rightAvg = rightSum / (n - i - 1);
            }

            // Calculate absolute difference
            long difference = Math.abs(leftAvg - rightAvg);

            // Update minimum difference
            if (difference < minDifference) {
                minDifference = difference;
                result = i;
            }
        }

        return result;
    }
}