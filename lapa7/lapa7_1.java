package lapa7;

public class lapa7_1
{

    public static Resultat solve(int[][] grid) {
        int rowCount = grid.length;
        int columnCount = grid[0].length;

        long[][] bestCoins = new long[rowCount][columnCount];
        char[][] direction = new char[rowCount][columnCount];

        for (int row = 0; row < rowCount; row++) {
            for (int column = 0; column < columnCount; column++) {

                int coinsHere = grid[row][column];

                if (row == 0 && column == 0) {
                    bestCoins[row][column] = coinsHere;
                } else if (row == 0) {
                    bestCoins[row][column] = bestCoins[row][column - 1] + coinsHere;
                    direction[row][column] = 'R';
                } else if (column == 0) {
                    bestCoins[row][column] = bestCoins[row - 1][column] + coinsHere;
                    direction[row][column] = 'D';
                } else if (bestCoins[row][column - 1] >= bestCoins[row - 1][column])
                {
                    bestCoins[row][column] = bestCoins[row][column - 1] + coinsHere;
                    direction[row][column] = 'R';
                } else {
                    bestCoins[row][column] = bestCoins[row - 1][column] + coinsHere;
                    direction[row][column] = 'D';
                }
            }
        }

        StringBuilder resultPath = new StringBuilder();
        int row = rowCount - 1;
        int column = columnCount - 1;

        while (row > 0 || column > 0) {
            char step = direction[row][column];
            resultPath.append(step);

            if (step == 'R')
            {
                column--;
            } else
            {
                row--;
            }
        }

        resultPath.reverse();

        return new Resultat(bestCoins[rowCount - 1][columnCount - 1], resultPath.toString());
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
