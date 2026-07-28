class Solution {
    int[] dp;

    public int rob(int[] nums) {
        dp = new int[nums.length];
        Arrays.fill(dp, -1);

        return helper(0, nums);
    }

    public int helper(int idx, int[] nums) {

        if (idx >= nums.length) {
            return 0;
        }

        if (dp[idx] != -1) {
            return dp[idx];
        }

        dp[idx] = Math.max(
                helper(idx + 1, nums),
                nums[idx] + helper(idx + 2, nums));

        return dp[idx];
    }
}