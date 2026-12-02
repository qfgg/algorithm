import java.util.*;


class Solution {
    public int minMoves(int target, int maxDoubles) {
        int moves = 0, remain = target;
        while (remain > 1) {
            if (remain % 2 == 0 && maxDoubles > 0) {
                remain = remain >> 1;
                maxDoubles--;
            } else if (maxDoubles == 0) {
                moves += remain - 1;
                break;
            } else {
                remain--;
            }
            moves++;
        }
        return moves;
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int res = s.minMoves(19, 2);
      System.out.println(res);
  }
}
