
class Solution {
    public int pivotIndex(int[] nums) {

        int rightSum = 0;

        // Calculate total sum
        for (int val : nums) {
            rightSum += val;
        }

        int leftSum = 0;

        for (int i = 0; i < nums.length; i++) {

            // Check before including pivot element
            if (leftSum == rightSum - nums[i]) {
                return i;
            }

            // Move current element to left side
            leftSum += nums[i];
            rightSum -= nums[i];
        }

        return -1;
    }
}
