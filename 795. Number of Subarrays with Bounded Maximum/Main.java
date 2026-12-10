import java.util.*;


class Solution {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        Deque<Integer> q = new ArrayDeque<>();
        int i, n = nums.length, top, cnt = 0;
        int[] rbound = new int[n], lbound = new int[n];
        for (i = 0; i < n; i++) {
            while (!q.isEmpty() && nums[q.peek()] <= nums[i]) {
                top = q.pop();
                rbound[top] = i;
            }
            q.push(i);
        }
        while(!q.isEmpty()) {
            top = q.pop();
            rbound[top] = n;
        }
        for (i = n - 1; i >= 0; i--) {
            while (!q.isEmpty() && nums[q.peek()] < nums[i]) {
                top = q.pop();
                lbound[top] = i;
            }
            q.push(i);
        }
        while(!q.isEmpty()) {
            top = q.pop();
            lbound[top] = -1;
        }
        for (i = 0; i < n; i++) {
            if (nums[i] >= left && nums[i] <= right) {
                cnt += (rbound[i] - i) * (i - lbound[i]);
            }
        }
        return cnt;
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int[] nums = new int[]{2, 1, 4, 3};
      int left = 2;
      int right = 3;
      int res = s.kConcatenationMaxSum(nums, left, right);
      System.out.println(res);
  }
}
