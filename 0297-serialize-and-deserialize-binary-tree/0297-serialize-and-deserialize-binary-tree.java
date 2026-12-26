/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
     private int index=0;
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb=new StringBuilder();
       
        preorder(root,sb);
        return sb.toString();
    }
    private void preorder(TreeNode root ,StringBuilder sb){
     
         if(root==null)
         {sb.append("#,");
         return;}
        
            sb.append(root.val).append(",");
           
                preorder(root.left,sb);
          
        
        
            preorder(root.right,sb);
            
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
    
        if(data==null||data.isEmpty())return null;
        String[] value=data.split(",");
        index=0;

        return parse(value);
    }
    private  TreeNode parse(String[] value){
    String values=value[index++];
    if(values.equals("#"))return null;
    TreeNode root=new TreeNode(Integer.parseInt(values));
    root.left=parse(value);
    root.right=parse(value);
    return root;

  
    }
   
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));