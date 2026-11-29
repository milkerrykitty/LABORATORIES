package lapa7;

public class lapa7_1
{

    public static Resultat solve(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        long[][] dp = new long[n][m];
        char[][] path = new char[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                int coins = grid[i][j];

                if (i == 0 && j == 0) {
                    dp[i][j] = coins;
                } else if (i == 0) {
                    dp[i][j] = dp[i][j - 1] + coins;
                    path[i][j] = 'R';
                } else if (j == 0) {
                    dp[i][j] = dp[i - 1][j] + coins;
                    path[i][j] = 'D';
                } else if (dp[i][j - 1] >= dp[i - 1][j])
                {
                    dp[i][j] = dp[i][j - 1] + coins;
                    path[i][j] = 'R';
                } else {
                    dp[i][j] = dp[i - 1][j] + coins;
                    path[i][j] = 'D';
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        int i = n - 1;
        int j = m - 1;

        while (i > 0 || j > 0) {
            char move = path[i][j];
            sb.append(move);

            if (move == 'R')
            {
                j--;
            } else
            {
                i--;
            }
        }

        sb.reverse();

        return new Resultat(dp[n - 1][m - 1], sb.toString());
    }

    public static class Resultat
    {
        public final long maxCoins;
        public final String path;

        public Resultat(long maxCoins, String path)
        {
            this.maxCoins = maxCoins;
            this.path = path;
        }
    }
}