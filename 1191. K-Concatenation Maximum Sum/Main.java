import java.util.*;


class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {
        long maxMid = Long.MIN_VALUE, maxExpand = Long.MIN_VALUE, presum = 0, total, maxPreSum = Long.MIN_VALUE, minPreSum = 0, maxSurSum = Long.MIN_VALUE;
        boolean hasNeg = false, hasPos = false;
        int i, n = arr.length, mod = 1000000007;
        for (i = 0; i < n; i++) {
            if (arr[i] < 0) {
                hasNeg = true;
            } else if (arr[i] > 0) {
                hasPos = true;
            }
            presum += arr[i];
            maxPreSum = Math.max(presum, maxPreSum);
            minPreSum = Math.min(presum, minPreSum);
            maxMid = Math.max(presum - minPreSum, maxMid);
        }
        if (hasNeg && !hasPos) {
            return 0;
        }
        total = presum;
        if (!hasNeg && hasPos) {
            return (int)((total * k) % mod);
        }
        presum = 0;
        for (i = n - 1; i >= 0; i--) {
            presum += arr[i];
            maxSurSum = Math.max(presum, maxSurSum);
        }
        maxMid = maxMid % mod;
        if (k == 1) {
            maxExpand = Math.max(maxPreSum, maxSurSum);
        } else {
            maxExpand = total <= 0 ? (maxPreSum + maxSurSum) % mod : (maxPreSum + maxSurSum + (total * (k - 2)) % mod) % mod;
        }
        return (int)Math.max(maxMid, maxExpand);
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int[] arr = new int[]{-5,-2,0,0,3,9,-2,-5,4};
      int k = 5;
      int res = s.kConcatenationMaxSum(arr, k);
      System.out.println(res);
  }
}
