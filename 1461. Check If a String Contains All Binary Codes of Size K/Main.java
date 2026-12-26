import java.util.*;


class Solution {
    public boolean hasAllCodes(String s, int k) {
        int l = s.length();
        if (l <= k) {
            return false;
        }
        int c = 1 << (k - 1), cur = 0, i, cnt = 1, total = 1 << k;
        boolean[] visited = new boolean[total];
        for (i = 0; i < k; i++) {
            cur = cur * 2 + (s.charAt(i) - '0');
        }
        visited[cur] = true;
        for (i = k; i < l; i++) {
            if ((cur & c) > 0) {
                cur -= c;
            }
            cur = cur * 2 + (s.charAt(i) - '0');
            if (!visited[cur]) {
                cnt++;
                visited[cur] = true;
            }
        }
        return cnt == total;
    }
}
public class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        String str = "00110110";
        int k = 2;
        boolean res = s.hasAllCodes(str, k);
        System.out.println(res);
    }
}
