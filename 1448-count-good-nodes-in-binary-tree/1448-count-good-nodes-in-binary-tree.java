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
    public int goodNodes(TreeNode root) {
         if(root==null)return 0;
         return dfs(root,root.val);
    }
    private int dfs(TreeNode root,int maxsofar){
   if(root==null)return 0;
  int count=0;
   if(root.val>=maxsofar){
    count=1;
   }
 maxsofar=Math.max(root.val,maxsofar);
int left=dfs(root.left,maxsofar);
 int right = dfs(root.right,maxsofar);

 return count+left+right;
}
}