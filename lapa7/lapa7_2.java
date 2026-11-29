package lapa7;

public class lapa7_2 {

    public static int[] solve(int[] a) {
        int n = a.length;
        int[] dp = new int[n];
        int[] prev = new int[n];

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            prev[i] = -1;

            for (int j = 0; j < i; j++) {
                if (a[j] < a[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
        }

        int max = 0;
        int pos = 0;

        for (int i = 0; i < n; i++) {
            if (dp[i] > max) {
                max = dp[i];
                pos = i;
            }
        }

        int[] ans = new int[max];
        int k = max - 1;

        while (pos != -1) {
            ans[k] = a[pos];
            k--;
            pos = prev[pos];
        }

        return ans;
    }
}