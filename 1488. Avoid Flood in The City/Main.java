import java.util.*;


class Solution {
    public int[] avoidFlood(int[] rains) {
        int n = rains.length, i = 0, cur = -1, qIdx;
        int[] ret = new int[n];
        Map<Integer, Integer> lake2Queue = new HashMap<>();
        List<Queue<Integer>> zeros =  new ArrayList<>();
        Queue<Integer> q;
        while (i < n && rains[i] == 0) {
            ret[i] = 1;
            i++;
        }
        while (i < n) {
            if (rains[i] > 0) {
                if (lake2Queue.containsKey(rains[i])) {
                    qIdx = lake2Queue.get(rains[i]);
                    if (zeros.size() < qIdx + 1) {
                        return new int[]{};
                    }
                    q = zeros.get(qIdx);
                    while (q.isEmpty()) {
                        qIdx++;
                        if (zeros.size() < qIdx + 1) {
                            return new int[]{};
                        }
                        q = zeros.get(qIdx);
                    }
                    ret[q.poll()] = rains[i];
                }
                lake2Queue.put(rains[i], cur + 1);
                ret[i] = -1;
            } else {
                if (rains[i - 1] > 0) {
                    q = new LinkedList<>();
                    zeros.add(q);
                    cur++;
                } else {
                    q = zeros.get(cur);
                }
                q.add(i);
                ret[i] = 1;
            }
            i++;
        }
        return ret;
    }
}
public class Main {
  public static void main(String[] args) {
      Solution s = new Solution();
      int[] nums = new int[]{1,0,2,0,3,0,2,0,0,0,1,2,3};
      int[] res = s.avoidFlood(nums);
      System.out.println(Arrays.toString(res));
  }
}
