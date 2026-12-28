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
    int c=0;
    public int countDominantNodes(TreeNode root) {
        helper(root);
        return c;
    }
    public int helper(TreeNode root){
        if(root == null)
        return Integer.MIN_VALUE;
        if(root.left == null && root.right == null)
        {
            c++;
            return root.val;
        }
        int l=helper(root.left);
        int r=helper(root.right);

        int max=Math.max(l,r);
        if(root.val>=max)c++;
        return Math.max(root.val,max);
    }
}