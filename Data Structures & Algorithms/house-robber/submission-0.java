class Solution {
    int[] dp;

    public int rob(int[] nums) {
        dp = new int[nums.length];
        Arrays.fill(dp, -1);

        return helper(0, nums, 0);
    }

    public int helper(int idx, int[] nums, int cost) {

        if (idx >= nums.length) {
            return cost;
        }

        if (dp[idx] != -1) {
            return cost + dp[idx];
        }

        dp[idx] = Math.max(
                helper(idx + 1, nums, 0),
                helper(idx + 2, nums, nums[idx]));

        return cost + dp[idx];
    }
}