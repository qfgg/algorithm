import java.util.*;


class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int pile : piles) {
            maxHeap.add(pile);
        }
        Integer top;
        int sum = 0;
        while (k > 0) {
            top = maxHeap.poll();
            maxHeap.add(top - top / 2);
            k--;
        }
        for (int num : maxHeap) {
            sum += num;
        }
        return sum;
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int[] piles = new int[]{4, 3, 6, 7};
      int k = 3;
      int res = s.peopleAwareOfSecret(piles, k);
      System.out.println(res);
  }
}
