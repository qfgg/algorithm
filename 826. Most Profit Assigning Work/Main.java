import java.util.*;


class Solution {
    public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
        int i, j = 0, n = difficulty.length, m = worker.length, max = 0, top;
        Integer[] idx = new Integer[n];
        for (i = 0; i < n; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, (a, b) -> difficulty[a] - difficulty[b]);
        Arrays.sort(worker);
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> profit[b] - profit[a]);
        for (i = 0; i < m; i++) {
            while (j < n && worker[i] >= difficulty[idx[j]]) {
                pq.add(idx[j]);
                j++;
            }
            if (!pq.isEmpty()) {
                top = pq.peek();
                max += profit[top];
            }
        }
        return max;
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int[] difficulty = new int[]{68,35,52,47,86};
      int[] profit = new int[]{67,17,1,81,3};
      int[] worker = new int[]{92,10,85,84,82};
      int res = s.maxProfitAssignment(difficulty, profit, worker);
      System.out.println(res);
  }
}
