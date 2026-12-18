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
    public void recoverTree(TreeNode root) {
 
        PriorityQueue<Integer>min=new PriorityQueue<>();
       addvalue(root,min);
        recover(root,min);
        
       

    }
    public void recover(TreeNode root,PriorityQueue<Integer>min){
        if(root==null)return;
        
        recover(root.left,min);
        root.val=min.poll();
        recover(root.right,min);
        
    }
    public void addvalue(TreeNode root,PriorityQueue<Integer>min){
         if(root==null)return;
        min.offer(root.val);

        addvalue(root.left,min);

        addvalue(root.right,min);

    }
}