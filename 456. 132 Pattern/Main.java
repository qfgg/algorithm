import java.util.*;


class Solution {
    public boolean find132pattern(int[] nums) {
        int i, n = nums.length;
        if (n < 3) {
            return false;
        }
        int[] lmin = new int[n];
        lmin[0] = Integer.MAX_VALUE;
        lmin[1] = nums[0];
        for (i = 2; i < n; i++) {
            lmin[i] = Math.min(lmin[i - 1], nums[i - 1]);
        }
        Deque<Integer> ms = new ArrayDeque<>();
        int top;
        for (i = n - 1; i >= 0; i--) {
            while (!ms.isEmpty() && nums[i] > nums[ms.peek()]) {
                top = ms.pop();
                if (lmin[i] < nums[i] && lmin[i] < nums[top]) {
                    return true;
                }
            }
            ms.push(i);
        }
        return false;
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int[] nums = new int[]{2,1,3};
      boolean res = s.find132pattern(nums);
      System.out.println(res);
  }
}
