import java.util.*;


class Solution {
    public int compareVersion(String version1, String version2) {
        String[] v1 = version1.split("\\."), v2 = version2.split("\\.");
        int n1 = v1.length, n2 = v2.length, n = Math.max(n1, n2), i, cur1, cur2;
        for (i = 0; i < n; i++) {
            cur1 = i >= n1 ? 0 : Integer.parseInt(v1[i]);
            cur2 = i >= n2 ? 0 : Integer.parseInt(v2[i]);
            if (cur1 > cur2) {
                return 1;
            }
            if (cur1 < cur2) {
                return -1;
            }
        }
        return 0;
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      String version1 = "1.2", version2 = "1.10";
      int res = s.compareVersion(version1, version2);
      System.out.println(res);
  }
}
