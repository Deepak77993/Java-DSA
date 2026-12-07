/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSymmetric(TreeNode root) {
        root.left=half_invert(root.left);
        return check_equalNode(root.left,root.right);
    }

    public TreeNode half_invert(TreeNode half){
        if(half == null) return null;

        TreeNode temp = half.left;
        half.left = half.right;
        half.right = temp;
        half_invert(half.left);
        half_invert(half.right);

        return half;
    }

    public boolean check_equalNode(TreeNode p, TreeNode q){
        if(p == null && q == null) return true;
        if(p == null || q == null) return false;

        if(p.val != q.val) return false;

        if(!check_equalNode(p.left,q.left) || !check_equalNode(p.right,q.right)){
            return false;
        }
        return true;
    }
}