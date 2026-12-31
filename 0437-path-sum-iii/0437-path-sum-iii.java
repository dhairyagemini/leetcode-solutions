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
    HashMap<Long,Integer> map=new HashMap<>();
    public int pathSum(TreeNode root, int target) {
        map.clear();
        map.put(0L,1);
        return dfstravels(root,target,0L);
    }
    private int dfstravels(TreeNode root,int target,long current){
        if(root==null)return 0;
        
         current +=root.val;
    int count=map.getOrDefault(current-target,0);
    map.put(current,map.getOrDefault(current,0)+1);
        
       count+=dfstravels(root.left,target,current);
       count+=dfstravels(root.right,target,current);

       map.put(current,map.get(current)-1);
       return count;
       
       }
    }

