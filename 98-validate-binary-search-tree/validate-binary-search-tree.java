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
   
    public boolean solve(long max,long min,TreeNode root){

        if(root ==null){
            return true;
        }

        int val=root.val;

        if(val >=max || val<=min){
            return false;
        }

        return solve(val,min,root.left)&& solve(max,val,root.right);
    }
  
    public boolean isValidBST(TreeNode root) {
     
        long max=Long.MAX_VALUE;
        long min=Long.MIN_VALUE;

        return solve(max,min,root);
    }
}