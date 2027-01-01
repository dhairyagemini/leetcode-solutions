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
     ArrayList<int[]>node=new ArrayList<>();
     List<List<Integer>>result=new ArrayList<>();
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        dfs(root,0,0,node);

        node.sort((a,b) -> {
            if(a[0]!=b[0])return Integer.compare(a[0],b[0]);
            if(a[1]!=b[1])return Integer.compare(a[1],b[1]);
           return Integer.compare(a[2],b[2]);
          }); 
           int prev=Integer.MIN_VALUE;
           List<Integer>current=null;
           for(int[] entry:node){
           int col=entry[0];
           int val=entry[2];
           
           if(col!=prev){
            current=new ArrayList<>();
            result.add(current);
            prev=col;
           }
           current.add(val);
           }
           return result;



        
    }
    private void dfs(TreeNode root,int row,int col,List<int[]>node){
        if(root==null)return;
        node.add(new int []{col,row,root.val});

       
    dfs(root.left,row+1,col-1,node);
    dfs(root.right,row+1,col+1,node);

        

     
    }
}