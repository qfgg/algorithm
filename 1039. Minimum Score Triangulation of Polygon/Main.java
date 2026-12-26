import java.util.*;


class Solution {
    public int minScoreTriangulation(int[] values) {
        int n = values.length;
        if (n == 3) {
            return values[0] * values[1] * values[2];
        }
        int i, j, k, p1, p;
        int[][] dp = new int[n][n];
        for (j = 0; j < n - 2; j++) {
            dp[2][j] = values[j] * values[j + 1] * values[j + 2];
        }
        for (i = 3; i < n; i++) {
            for (j = 0; j < n - i; j++) {
                dp[i][j] = Integer.MAX_VALUE;
                p1 = values[j] * values[j + i];
                for (k = j + 1; k < j + i; k++) {
                    p = p1 * values[k];
                    if (k == j + 1) {
                        dp[i][j] = Math.min(dp[i][j], p + dp[i - 1][j + 1]);
                    } else if (k == j + i - 1) {
                        dp[i][j] = Math.min(dp[i][j], p + dp[i - 1][j]);
                    } else {
                        dp[i][j] = Math.min(dp[i][j], p + dp[k - j][j] + dp[j + i - k][k]);
                    }
                }
            }
        }
        return dp[n - 1][0];
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int[] values = new int[]{4,3,1,3};
      int res = s.minScoreTriangulation(values);
      System.out.println(res);
  }
}
