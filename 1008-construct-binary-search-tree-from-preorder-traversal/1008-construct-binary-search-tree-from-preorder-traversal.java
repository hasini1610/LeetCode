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
    public TreeNode construct(int[] preorder,int bound,int[] i){
        if(i[0]==preorder.length||preorder[i[0]]>bound){
            return null;
        }
        TreeNode node=new TreeNode(preorder[i[0]++]);
        node.left=construct(preorder,node.val,i);
        node.right=construct(preorder,bound,i);
        return node;
    }
    public TreeNode bstFromPreorder(int[] preorder) {
        return construct(preorder,Integer.MAX_VALUE,new int[]{0});
    }
}