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
     List<List<Integer>>result=new ArrayList<>();
       if(root==null)return result;
        Queue<TreeNode>q=new LinkedList<>();
        q.offer(root);
        
        while(!q.isEmpty()){
            List<Integer>list=new ArrayList<>();
            int size=q.size();

            for(int i=0;i<size;i++){
                TreeNode store=q.poll();

                list.add(store.val);

                if(store.left!=null)q.offer(store.left);
                if(store.right!=null)q.offer(store.right);


            }
            result.add(list);

        }
        return result;
    }
}