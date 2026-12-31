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
    public boolean check(TreeNode root,int target,int sum){
        if(root==null){
            return false;
        }
        sum+=root.val;
        if(sum==target && root.left==null && root.right==null){
            return true;
        }
        if(root.left!=null){
            boolean l=check(root.left,target,sum);
            if(l==true) return true;
        }
        if(root.right!=null){
            boolean r=check(root.right,target,sum);
            if(r==true) return true;
        }
        return false;
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return check(root,targetSum,0);
    }
}