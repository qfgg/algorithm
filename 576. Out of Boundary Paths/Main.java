import java.util.*;


class Solution {
    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        int cnt = 0, mod = 1000000007, i, j, l, k, nr, nc;
        int[][][] dp = new int[maxMove + 1][m][n];
        int[] dir = new int[]{0, -1, 0, 1, 0};
        dp[0][startRow][startColumn] = 1;
        for (l = 1; l <= maxMove; l++) {
            for (i = 0; i < m; i++) {
                for (j = 0; j < n; j++) {
                    if (dp[l - 1][i][j] > 0) {
                        for (k = 0; k < 4; k++) {
                            nr = i + dir[k];
                            nc = j + dir[k + 1];
                            if (nr == -1 || nr == m || nc == -1 || nc == n) {
                                cnt = (cnt + dp[l - 1][i][j]) % mod;
                            } else {
                                dp[l][nr][nc] = (dp[l][nr][nc] + dp[l - 1][i][j]) % mod;
                            }
                        }
                    }
                }
            }
        }
        return cnt;
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int m = 1;
      int n = 3;
      int maxMove = 3;
      int startRow = 0;
      int startColumn = 1;
      int[] res = s.findPaths(m, n, maxMove, startRow, startColumn);
      System.out.println(Arrays.toString(res));
  }
}
