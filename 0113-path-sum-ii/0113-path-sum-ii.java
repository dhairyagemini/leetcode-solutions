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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<Integer>path=new ArrayList<>();
         List<List<Integer>>ans=new ArrayList<>();
         find(root,targetSum,path,ans);
         return ans;
    }
    public boolean find(TreeNode root,int targetSum,List<Integer>path,List<List<Integer>>ans){
        if(root==null)return false;
        path.add(root.val); 
        if(root.left==null&&root.right==null&&targetSum==root.val){
            ans.add( new ArrayList<>(path));
        }
           int remain=targetSum-root.val;
        find(root.left,remain,path,ans);
        find(root.right,remain,path,ans);
        path.remove(path.size()-1);
        return false;

        
    }
}