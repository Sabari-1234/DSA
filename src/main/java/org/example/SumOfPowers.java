package org.example;

public class SumOfPowers {
    public static void main(String[] args) {
        int count = numberOfWays(259, 1);
        System.out.println(count % 1_000_000_007);
    }

    public static int numberOfWays(int n, int x) {
        int maxNum = (int) Math.pow(n, 1.0 / x);
        int[] powers = new int[maxNum + 1];
        for (int i = 1; i <= maxNum; i++) {
            powers[i] = (int) Math.pow(i, x);
        }

        int[][] dp = new int[maxNum + 1][n + 1];
        for (int i = 0; i <= maxNum; i++) {
            for (int j = 0; j <= n; j++) {
                dp[i][j] = -1;
            }
        }

        return findCount(n, 0, 1, maxNum, powers, dp);
    }

    private static int findCount(int target, int sum, int num, int maxNum, int[] powers, int[][] dp) {
        if (sum == target) return 1;
        if (sum > target || num > maxNum) return 0;
        if (dp[num][sum] != -1) return dp[num][sum];

        // Option 1: skip this num
        int skip = findCount(target, sum, num + 1, maxNum, powers, dp);

        // Option 2: take this num
        int take = findCount(target, sum + powers[num], num + 1, maxNum, powers, dp);

        return dp[num][sum] = skip + take;
    }
}
