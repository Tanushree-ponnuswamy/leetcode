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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>>l1=new ArrayList<>();
        if(root==null){
            return l1;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            List<Integer>list=new ArrayList<>();
            int size=q.size();
            for(int i=0;i<size;i++){
                TreeNode a=q.poll();
                list.add(a.val);
                if(a.left!=null){
                    q.offer(a.left);
                }
                if(a.right!=null){
                    q.offer(a.right);
                }
            }
            l1.add(list);
        }
        return l1;
    }
}