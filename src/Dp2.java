
public class Dp2 {

    public static void main(String[] args) {

        int n = 6;
        int[] blocked = {2, 5};

        int MOD = 1000000007;

        boolean[] isBlocked = new boolean[n + 1];

        for (int floor : blocked) {
            isBlocked[floor] = true;
        }

        if (isBlocked[n]) {
            System.out.println(0);
            return;
        }

        long[] dp = new long[n + 1];

        dp[0] = 1;

        for (int i = 1; i <= n; i++) {

            if (isBlocked[i]) {
                dp[i] = 0;
                continue;
            }

            dp[i] = dp[i - 1];

            if (i >= 2) {
                dp[i] = (dp[i] + dp[i - 2]) % MOD;
            }

            if (i >= 3) {
                dp[i] = (dp[i] + dp[i - 3]) % MOD;
            }
        }

        System.out.println(dp[n]);
    }
}
