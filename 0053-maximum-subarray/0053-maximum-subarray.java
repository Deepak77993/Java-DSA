class Solution {
    public int maxSubArray(int[] nums) {

        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int currentElement = nums[i];

            currentSum = currentSum + nums[i];
            currentSum = Math.max(currentElement, currentSum);

            maxSum = Math.max(maxSum, currentSum);

        }
        return maxSum;
    }
}