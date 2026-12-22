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
    public TreeNode func(int[] preorder,int preStart,int preEnd,int[] inorder,
                            int inStart,int inEnd,Map<Integer,Integer>inMpp){
        if(preStart>preEnd||inStart>inEnd) return null;
        TreeNode root=new TreeNode(preorder[preStart]);
        int inRoot=inMpp.get(root.val);
        int numsLeft=inRoot-inStart;
        root.left=func(preorder,preStart+1,preStart+numsLeft,
                    inorder,inStart,inRoot-1,inMpp);
        root.right=func(preorder,preStart+numsLeft+1,preEnd,
                inorder,inStart+numsLeft+1,inEnd,inMpp);
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer,Integer>inMpp=new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            inMpp.put(inorder[i],i);
        }
        TreeNode root=func(preorder,0,preorder.length-1,inorder,0,inorder.length-1,inMpp);
        return root;
    }
}