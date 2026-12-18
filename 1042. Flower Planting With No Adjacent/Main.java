import java.util.*;


class Solution {
    public int[] gardenNoAdj(int n, int[][] paths) {
        int[] ret = new int[n];
        Set<Integer>[] edges = new Set[n];
        for (int[] path : paths) {
            if (edges[path[0] - 1] == null) {
                edges[path[0] - 1] = new HashSet<>();
            }
            if (edges[path[1] - 1] == null) {
                edges[path[1] - 1] = new HashSet<>();
            }
            edges[path[0] - 1].add(path[1] - 1);
            edges[path[1] - 1].add(path[0] - 1);
        }
        int choice, i;
        for (i = 0; i < n; i++) {
            if (ret[i] == 0) {
                choice = 15;
                if (edges[i] != null) {
                    for (Integer nb : edges[i]) {
                        if (ret[nb] != 0) {
                            choice = choice & ~(1 << (ret[nb] - 1));
                        }
                    }
                }
                ret[i] = Integer.numberOfTrailingZeros(choice) + 1;
            }
        }
        return ret;
    }
}
public class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        int n = 4;
        int[][] paths = new int[][]{};
        int[] res = s.gardenNoAdj(n, paths);
        System.out.println(Arrays.toString(res));
    }
}
