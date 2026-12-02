import java.util.*;


class Solution {
    public int numSquares(int n) {
        List<Integer> sq = new ArrayList<>();
        int i = 1, square = i * i, m, j, cur;
        while (square <= n) {
            sq.add(square);
            i++;
            square = i * i;
        }
        m = sq.size();
        int[][] dp = new int[m][n + 1];
        cur = sq.get(0);
        for (j = 0; j <= n; j++) {
            dp[0][j] = j >= cur ? dp[0][j - cur] + 1 : 0;
        }
        for (i = 1; i < m; i++) {
            for (j = 1; j <= n; j++) {
                cur = sq.get(i);
                dp[i][j] = j < cur ? dp[i - 1][j] : Math.min(dp[i][j - cur] + 1, dp[i - 1][j]);
            }
        }
        return dp[m - 1][n];
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int res = s.numSquares(8285);
      System.out.println(res);
  }
}
