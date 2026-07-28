class Solution {

    int[] dp;

    public int minCostClimbingStairs(int[] cost) {

        dp = new int[cost.length];
        Arrays.fill(dp, -1);

        return Math.min(solve(0, cost), solve(1, cost));
    }

    private int solve(int idx, int[] cost) {

        if (idx >= cost.length)
            return 0;

        if (dp[idx] != -1)
            return dp[idx];

        dp[idx] = cost[idx] + Math.min(
                solve(idx + 1, cost),
                solve(idx + 2, cost));

        return dp[idx];
    }
}