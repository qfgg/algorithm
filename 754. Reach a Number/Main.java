import java.util.*;


class Solution {
    public int reachNumber(int target) {
        long sum;
        int l = 1, t = Math.abs(target), r = t, m, firstBigger = t, min;
        while (l < r) {
            m = (l + r) / 2;
            sum = (long)m * (1 + m) / 2;
            if (sum == t) {
                return m;
            }
            if (sum < t) {
                l = m + 1;
            } else {
                firstBigger = Math.min(firstBigger, m);
                r = m;
            }
        }
        sum = (long)firstBigger * (1 + firstBigger) / 2;
        min = (sum - t) % 2 == 0 ? firstBigger : firstBigger + 2;
        if (min > firstBigger && (firstBigger + 1) % 2 == 1) {
            return firstBigger + 1;
        }
        return min;
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int res = s.reachNumber(1000000000);
      System.out.println(res);
  }
}
