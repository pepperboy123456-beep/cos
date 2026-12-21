/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.serializeanddeserializebinarytree_lc297.rev1;

import java.util.LinkedList;
import java.util.Queue;

import binarytree.revisit.Tree;
import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class LevelOrderTraversal {
    private static final String spliter = ",";
    private static final String NN = "X";
    Tree tree;
    
    public LevelOrderTraversal() {
        tree = new Tree();
        int[] vals = {30, 40, 60, 20, 50, 35, 45};
        for(int i = 0;i<vals.length;i++)
            tree.insert(vals[i]);  
    }
    
    public static void main(String[] args) {
        LevelOrderTraversal obj = new LevelOrderTraversal();
       
        String serializeOutput = obj.serialize(obj.tree.root);
        System.out.println("serializeOutput : " + serializeOutput);
        System.out.println("");
        
        System.out.println("DeserializeOutput : ");
        obj.tree.inorder(obj.deserialize(serializeOutput));
    }
    
    // Tree to string
    public String serialize(TreeNode root) {
        if (root == null) return "";
        Queue<TreeNode> q = new LinkedList<>();
        StringBuilder res = new StringBuilder();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            if (node == null) {
                res.append("n ");
                continue;
            }
            res.append(node.val + " ");
            q.add(node.left);
            q.add(node.right);
        }
        return res.toString();
    }

    public TreeNode deserialize(String data) {
        if (data == "") return null;
        Queue<TreeNode> q = new LinkedList<>();
        String[] values = data.split(" ");
        TreeNode root = new TreeNode(Integer.parseInt(values[0]));
        q.add(root);
        for (int i = 1; i < values.length; i++) {
            TreeNode parent = q.poll();
            if (!values[i].equals("n")) {
                TreeNode left = new TreeNode(Integer.parseInt(values[i]));
                parent.left = left;
                q.add(left);
            }
            if (!values[++i].equals("n")) {
                TreeNode right = new TreeNode(Integer.parseInt(values[i]));
                parent.right = right;
                q.add(right);
            }
        }
        return root;
    }
}
