package org.example;


import java.util.LinkedList;
import java.util.Queue;

// Definition for a binary tree node.
 class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode(int x) { val = x; }
 }
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        Queue<TreeNode> que = new LinkedList<>();
        que.add(root);
        StringBuilder sb = new StringBuilder();
        while(!que.isEmpty()){
            TreeNode top = que.remove();
            if(top != null){
                sb.append((int)Math.log10(top.val)+1).append('#').append(top.val);
                que.add(top.left);
                que.add(top.right);
            }
            else{
                sb.append(4).append('#').append("null");
            }
        }
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        int i = 0;
        int n = data.length();
        Queue<TreeDet> que = new LinkedList<>();
        TreeNode root = null;
        System.out.println(data);
        while(i < n){
            int j = i;
            while(data.charAt(j) != '#') j++;
            int length = Integer.parseInt(data.substring(i, j));
            j++;
            String str = data.substring(j, j+length);
            TreeNode node = null;
            if(!str.equals("null")){
                int val = Integer.parseInt(str);
                node = new TreeNode(val);

            }

            if(que.isEmpty()) root = node;
            if(!que.isEmpty()){
                TreeDet top = que.peek();
                TreeNode topNode = top.node;

                if(topNode == null){
                    que.remove();
                }
                else if(!top.left){
                    System.out.println(topNode.val);
                    topNode.left = node;
                    top.left = true;
                }
                else{
                    topNode.right = node;
                    que.remove();
                }
            }
            que.add(new TreeDet(node));
            i = j + length;
        }
        return root;
    }
    class TreeDet{
        TreeNode node;
        boolean left;
        TreeDet(TreeNode node){
            this.node = node;
        }
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));