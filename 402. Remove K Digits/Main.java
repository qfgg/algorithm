import java.util.*;


class Solution {
    public String removeKdigits(String num, int k) {
        int n = num.length();
        if (n == k) {
            return "0";
        }
        char[] digits = num.toCharArray();
        StringBuilder sb = new StringBuilder();
        PriorityQueue<Integer> pq = new PriorityQueue<>((a , b) -> {
            if (digits[a] == digits[b]) {
                return a - b;
            }
            return digits[a] - digits[b];
        });
        int i, rbound = k, cur = -1, min, toAdd = n - k;
        for (i = 0; i < rbound; i++) {
            pq.add(i);
        }
        while (toAdd > 0) {
            pq.add(rbound);
            do {
                min = pq.poll();
            } while (min < cur);
            cur = min;
            if (!sb.isEmpty() || digits[cur] != '0') {
                sb.append(digits[cur]);
            }
            rbound++;
            toAdd--;
        }
        return sb.isEmpty() ? "0" : sb.toString();
    }
}
public class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        String num = "10";
        int k = 1;
        String res = s.removeKdigits(num, k);
        System.out.println(res);
    }
}
