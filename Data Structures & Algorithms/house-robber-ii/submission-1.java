class Solution {

    int[] dp;

    public int rob(int[] nums) {

        int n = nums.length;

        if (n == 1)
            return nums[0];

        dp = new int[n];
        Arrays.fill(dp, -1);
        int ans1 = helper(0, n - 2, nums);

        dp = new int[n];
        Arrays.fill(dp, -1);
        int ans2 = helper(1, n - 1, nums);

        return Math.max(ans1, ans2);
    }

    public int helper(int idx, int end, int[] nums) {

        if (idx > end)
            return 0;

        if (dp[idx] != -1)
            return dp[idx];

        dp[idx] = Math.max(
                helper(idx + 1, end, nums),
                nums[idx] + helper(idx + 2, end, nums));

        return dp[idx];
    }
}