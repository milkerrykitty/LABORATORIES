package lapa7;

public class lapa7_2 {

    public static int[] solve(int[] numbers) {
        int length = numbers.length;
        int[] bestLength = new int[length];
        int[] previousIndex = new int[length];

        for (int current = 0; current < length; current++) {
            bestLength[current] = 1;
            previousIndex[current] = -1;

            for (int candidate = 0; candidate < current; candidate++) {
                if (numbers[candidate] < numbers[current]
                        && bestLength[candidate] + 1 > bestLength[current]) {
                    bestLength[current] = bestLength[candidate] + 1;
                    previousIndex[current] = candidate;
                }
            }
        }

        int longestLength = 0;
        int endIndex = 0;

        for (int current = 0; current < length; current++) {
            if (bestLength[current] > longestLength) {
                longestLength = bestLength[current];
                endIndex = current;
            }
        }

        int[] result = new int[longestLength];
        int fillIndex = longestLength - 1;

        while (endIndex != -1) {
            result[fillIndex] = numbers[endIndex];
            fillIndex--;
            endIndex = previousIndex[endIndex];
        }

        return result;
    }
}
