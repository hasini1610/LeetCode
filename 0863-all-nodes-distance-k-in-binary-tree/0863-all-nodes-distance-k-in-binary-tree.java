/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public void parent(TreeNode root,Map<TreeNode,TreeNode>parent_track){
        Queue<TreeNode>q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode node=q.poll();
            if(node.left!=null){
                parent_track.put(node.left,node);
                q.offer(node.left);
            }
            if(node.right!=null){
                parent_track.put(node.right,node);
                q.offer(node.right);
            }
        }
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode,TreeNode>parent_track=new HashMap<>();
        Map<TreeNode,Boolean>visited=new HashMap<>();
        Queue<TreeNode>q=new LinkedList<>();
        parent(root,parent_track);
        q.offer(target);
        visited.put(target,true);
        int level=0;
        while(!q.isEmpty()){
            int n=q.size();
            if(level==k) break;
            level++;
            for(int i=0;i<n;i++){
                TreeNode node=q.poll();
                if(node.left!=null && visited.get(node.left)==null){
                    visited.put(node.left,true);
                    q.offer(node.left);
                }
                if(node.right!=null && visited.get(node.right)==null){
                    visited.put(node.right,true);
                    q.offer(node.right);
                }
                if(parent_track.get(node)!=null && visited.get(parent_track.get(node))==null){
                    visited.put(parent_track.get(node),true);
                    q.offer(parent_track.get(node));
                }
            }
        }
        List<Integer>ans=new ArrayList<>();
        while(!q.isEmpty()){
            TreeNode x=q.poll();
            ans.add(x.val);
        }
        return ans;
    }
}