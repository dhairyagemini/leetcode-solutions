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
    private static final int INF=1_000_000;
    static class State{
        int covered;
        int uncovered;
        int hascamera;
        State(int covered,int uncovered,int hascamera){
            this.covered=covered;
            this.uncovered=uncovered;
            this.hascamera=hascamera;
        }
    }
    int ans=0;
    public int minCameraCover(TreeNode root) {
      State result=  dfs(root);
      return Math.min(result.covered,result.hascamera);
        
    }
    public State dfs(TreeNode root){
        if(root==null)return new State(0,INF,INF);
        State left=dfs(root.left);
        State right=dfs(root.right);

        int covered=Math.min(left.hascamera+right.covered,Math.min(left.covered+right.hascamera,left.hascamera+right.hascamera));


        int uncovered=left.covered+right.covered;

        int hascamera=1+Math.min(left.covered,Math.min(left.hascamera,left.uncovered))
        +Math.min(right.covered,Math.min(right.uncovered,right.hascamera));

         

        return new State(covered,uncovered,hascamera);

    }
}