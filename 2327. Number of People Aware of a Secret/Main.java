import java.util.*;


class Solution {
    public int peopleAwareOfSecret(int n, int delay, int forget) {
        long[] add = new long[n + 1];
        long cur = 1, diff = 0;
        int i, mod = 1000000007;
        add[1 + delay]++;
        if (1 + forget <= n) {
            add[1 + forget]--;
            cur--;
        }
        for (i = 1; i <= n; i++) {
            diff = ((diff + add[i]) % mod + mod) % mod;
            if (i + delay <= n) {
                add[i + delay] = ((add[i + delay] + diff) % mod + mod) % mod;
            }
            if (i + forget <= n) {
                add[i + forget] = ((add[i + forget] - diff) % mod + mod) % mod;
            } else {
                cur = (cur + diff) % mod;
            }
        }
        return (int)cur;
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int res = s.peopleAwareOfSecret(289,7,23);
      System.out.println(res);
  }
}
