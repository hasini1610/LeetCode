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
    public void func(TreeNode node,String s,List<String>ans){
        if(node==null) return;
        s=s+node.val;
        if(node.left==null && node.right==null){
            ans.add(new String(s));
        }
        s=s+"->";
        func(node.left,s,ans);
        func(node.right,s,ans);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String>ans=new ArrayList<>();
        if(root==null) return ans;
        func(root,"",ans);
        return ans;
    }
}