
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long sumMax = 0;
        long sumMin = 0;

        for (int i = 0; i < n; i++) {
            long leftMin = 1;
            long rightMin = 1;

            long leftMax = 1;
            long rightMax = 1;

            // Find previous smaller element
            for (int j = i - 1; j >= 0; j--) {
                if (nums[j] > nums[i]) {
                    leftMin++;
                } else {
                    break;
                }
            }

            // Find next smaller element
            for (int j = i + 1; j < n; j++) {
                if (nums[j] >= nums[i]) {
                    rightMin++;
                } else {
                    break;
                }
            }

            // Find previous greater element
            for (int j = i - 1; j >= 0; j--) {
                if (nums[j] < nums[i]) {
                    leftMax++;
                } else {
                    break;
                }
            }

            // Find next greater element
            for (int j = i + 1; j < n; j++) {
                if (nums[j] <= nums[i]) {
                    rightMax++;
                } else {
                    break;
                }
            }

            sumMin += (long) nums[i] * leftMin * rightMin;
            sumMax += (long) nums[i] * leftMax * rightMax;
        }

        return sumMax - sumMin;
    }
}
