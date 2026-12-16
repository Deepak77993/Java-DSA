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
    static class pair{
        TreeNode node;
        int level;
        pair(TreeNode node,int level){
            this.node=node;
            this.level=level;
        }
    }
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        
        if(root == null) return ans;

        Queue<pair> q= new LinkedList<>();

        q.offer(new pair(root,0));
        ans.add(new ArrayList<>());

        int currLevel =0;

        while(!q.isEmpty()){
            pair front = q.poll();
            
            if(front.level != currLevel){
                currLevel++;
                ans.add(new ArrayList<>());
            }
            ans.get(currLevel).add(front.node.val);
            
            if(front.node.left != null) q.offer(new pair(front.node.left,front.level + 1));

             if(front.node.right != null) q.offer(new pair(front.node.right,front.level + 1 ));
        }
        return ans;
    }
}