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
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root==null) return "null";
        StringBuilder sb= new StringBuilder();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty())
        {
            TreeNode cur =q.poll();
            if(cur==null)
            {
            sb.append("null,"); continue;
            }
            sb.append(cur.val).append(",");
            q.add(cur.left);
            q.add(cur.right);
        }
        return  sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String s) {
     if(s.equals("null")) return null;
     String [] arr = s.split(",");
      TreeNode root = new TreeNode(Integer.parseInt(arr[0]));
      Queue<TreeNode> q = new LinkedList<>();
      q.add(root);
      int i=1;
      while(!q.isEmpty() && i<arr.length)
      {
        TreeNode cur = q.poll();
        if(!arr[i].equals("null"))
        {
            cur.left = new TreeNode(Integer.parseInt(arr[i]));
            q.add(cur.left);
            
        }
        i++;
         if(!arr[i].equals("null") && i<arr.length)
        {
            cur.right =new TreeNode(Integer.parseInt(arr[i])); 
            q.add(cur.right);
        }
        i++;
      }
      return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));