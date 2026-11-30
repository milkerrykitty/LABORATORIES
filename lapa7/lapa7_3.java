package lapa7;

public class lapa7_3
{

    public static int NOP(String firstText, String secondText) {
        int firstLength = firstText.length();
        int secondLength = secondText.length();

        int[][] commonLength = new int[firstLength + 1][secondLength + 1];

        for (int firstPos = 1; firstPos <= firstLength; firstPos++) {
            for (int secondPos = 1; secondPos <= secondLength; secondPos++) {

                if (firstText.charAt(firstPos - 1) == secondText.charAt(secondPos - 1)) {
                    commonLength[firstPos][secondPos] = commonLength[firstPos - 1][secondPos - 1] + 1;
                } 
                else 
                {
                    commonLength[firstPos][secondPos] = Math.max(
                            commonLength[firstPos - 1][secondPos],
                            commonLength[firstPos][secondPos - 1]);
                }
            }
        }
        return commonLength[firstLength][secondLength];
    }
}
