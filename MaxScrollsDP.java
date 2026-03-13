import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class MaxScrollsDP {
    private ArrayList<ArrayList<Integer>> safesDiscovered = new ArrayList<>();
    // Input format will be the same as following:
    // Number of safes
    // [Complexity,Scroll] Pair
    // [Complexity,Scroll] Pair
    // .
    // .
    // .
    // [Complexity,Scroll] Pair
    // See example provided below:
    // 3
    // [5,10]
    // [10,10]
    // [5,20]

    public MaxScrollsDP(ArrayList<ArrayList<Integer>> safesDiscovered) {
        this.safesDiscovered = safesDiscovered;
    }

    public ArrayList<ArrayList<Integer>> getSafesDiscovered() {
        return safesDiscovered;
    }

    public OptimalScrollSolution optimalSafeOpeningAlgorithm() throws FileNotFoundException {
        // Implement your dynamic programming algorithm using the equation 1
        // provided in the assignment file.

        int T = safesDiscovered.size();
        int maxPossibleKnowledge = 5 * T;
        int[][] dp = new int[T+1][maxPossibleKnowledge + 1];

        for (int i=0;i <= T;i++) {
            for (int k=0;k <= maxPossibleKnowledge;k++) {
                dp[i][k] = -1;
            }
        }
        dp[0][0] = 0;

        for (int i=1;i <= T;i++) {
            int CiKnowledge = safesDiscovered.get(i-1).get(0);
            int SiScrolls = safesDiscovered.get(i-1).get(1);

            for (int k=0;k <= maxPossibleKnowledge;k++) {
                if(k >= 5 && dp[i-1][k-5] != -1) {
                    dp[i][k] = Math.max(dp[i][k],dp[i-1][k-5]);
                }

                if(k + CiKnowledge <= maxPossibleKnowledge && dp[i-1][k + CiKnowledge] != -1) {
                    dp[i][k] = Math.max(dp[i][k],dp[i-1][k + CiKnowledge] + SiScrolls);
                }

                if(dp[i-1][k] != -1) {
                    dp[i][k] = Math.max(dp[i][k],dp[i-1][k]);
                }
            }
        }

        int maximumScrolls = 0;
        for (int k=0;k <= 5 * T;k++) {
            maximumScrolls = Math.max(maximumScrolls,dp[T][k]);
        }

        return new OptimalScrollSolution(safesDiscovered,maximumScrolls);
    }
}
