import java.util.*;


class Solution {
    int getMax(int start, int end, List<Integer> uniques, List<Integer> cnt) {
        int first = uniques.get(start) * cnt.get(start);
        if (start == end) {
            return first;
        }
        int i, cur;
        int[] dp = new int[end - start + 1];
        dp[0] = first;
        dp[1] = uniques.get(start + 1) * cnt.get(start + 1);
        for (i = start + 2; i <= end; i++) {
            cur = uniques.get(i) * cnt.get(i);
            dp[i - start] = i - start > 2 ? Math.max(dp[i - 2 - start], dp[i - 3 - start]) + cur : dp[i - 2 - start] + cur;
        }
        return Math.max(dp[end - start], dp[end - start - 1]);
    }
    public int deleteAndEarn(int[] nums) {
        Arrays.sort(nums);
        int i, n = nums.length, count = 0, start, max = 0;
        List<Integer> uniques = new ArrayList<>();
        List<Integer> cnt = new ArrayList<>();
        for (i = 0; i < n; i++) {
            count++;
            if (i == n - 1 || nums[i] != nums[i + 1]) {
                uniques.add(nums[i]);
                cnt.add(count);
                count = 0;
            }
        }
        n = uniques.size();
        start = 0;
        for (i = 0; i < n; i++) {
            if (i == n - 1 || uniques.get(i) + 1 != uniques.get(i + 1)) {
                max += getMax(start, i, uniques, cnt);
                start = i + 1;
            }
        }
        return max;
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int[] nums = new int[]{1,1,1,2,4,5,5,5,6};
      int res = s.deleteAndEarn(nums);
      System.out.println(res);
  }
}
