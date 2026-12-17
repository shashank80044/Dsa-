class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] = (i == 0) ? 1 : 2;
            right[i] = (i == n - 1) ? 1 : 2;
        }

        int ans = 2;

        // Longest arithmetic subarray ending at i
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
            ans = Math.max(ans, left[i]);
        }

        // Longest arithmetic subarray starting at i
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
            ans = Math.max(ans, right[i]);
        }

        // Try replacing each element nums[i]
        for (int i = 0; i < n; i++) {
            // Extend left subarray by changing nums[i]
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // Extend right subarray by changing nums[i]
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // Bridge nums[i - 1] and nums[i + 1] using a new nums[i]
            if (i > 0 && i + 1 < n) {
                int gap = nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    int diff = gap / 2;
                    int len = 3; // nums[i - 1], new nums[i], nums[i + 1]

                    if (i > 1 && nums[i - 1] - nums[i - 2] == diff) {
                        len += left[i - 1] - 1;
                    }
                    if (i + 2 < n && nums[i + 2] - nums[i + 1] == diff) {
                        len += right[i + 1] - 1;
                    }
                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}
