import java.util.*;


class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return nums[0];
        }
        int i, premin = 0, premax = 0, nonemptyPremax = nums[0], midmin = nums[0], midmax = nums[0];
        int[] presum = new int[n];
        for (i = 0; i < n; i++) {
            presum[i] = i == 0 ? nums[i] : presum[i - 1] + nums[i];
            midmax = Math.max(midmax, presum[i] - premin);
            midmin = i == n - 1 ? Math.min(midmin, presum[i] - nonemptyPremax) : Math.min(midmin, presum[i] - premax);
            premax = Math.max(premax, presum[i]);
            nonemptyPremax = Math.max(nonemptyPremax, presum[i]);
            premin = Math.min(premin, presum[i]);
        }
        return Math.max(midmax, presum[n - 1] - midmin);
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int[] nums = new int[]{-2};
      int res = s.maxSubarraySumCircular(nums);
      System.out.println(res);
  }
}
