import java.util.*;


class Solution {
    public int minPartitions(String n) {
        if (n.equals("0")) {
            return 1;
        }
        int i, l = n.length();
        char max = '0', cur;
        for (i = 0; i < l; i++) {
            cur = n.charAt(i);
            if (cur > max) {
                max = cur;
            }
            if (max == '9') {
                break;
            }
        }
        return max - '0';
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      String n = "27346209830709182346";
      int res = s.minPartitions(n);
      System.out.println(res);
  }
}
