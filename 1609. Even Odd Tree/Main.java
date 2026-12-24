import java.util.*;


class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
class Solution {
    public boolean isEvenOddTree(TreeNode root) {
        boolean odd = true;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int size = q.size(), preVal = Integer.MIN_VALUE;
        TreeNode cur;
        while (size > 0) {
            cur = q.poll();
            size--;
            if ((odd && (preVal >= cur.val || cur.val % 2 == 0)) || (!odd && (preVal <= cur.val || cur.val % 2 == 1))) {
                return false;
            }
            if (cur.left != null) {
                q.add(cur.left);
            }
            if (cur.right != null) {
                q.add(cur.right);
            }
            preVal = cur.val;
            if (size == 0) {
                size = q.size();
                odd = !odd;
                preVal = odd ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
        }
        return true;
    }
}
public class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(10);
        root.right = new TreeNode(4);
        root.left.left = new TreeNode(3);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);
        boolean res = s.isEvenOddTree(root);
        System.out.println(res);
    }
}
