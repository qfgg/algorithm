import java.util.*;


class Solution {
    public int countVowelStrings(int n) {
        int[][] dp = new int[n + 1][5];
        int i, j, k, sum = 0;
        for (i = 0; i < 5; i++) {
            dp[1][i] = 1;
        }
        for (i = 2; i <= n; i++) {
            for (j = 0; j < 5; j++) {
                for (k = 0; k <= j; k++) {
                    dp[i][j] += dp[i - 1][k];
                }
            }
        }
        for (i = 0; i < 5; i++) {
            sum += dp[n][i];
        }
        return sum;
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int res = s.countVowelStrings(33);
      System.out.println(res);
  }
}
