/*
 * LevelOrderTraversal.java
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

import binarytree.revisit.Tree;
import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 * https://www.youtube.com/watch?v=jwzo6IsMAFQ 
 *
 */
public class AftabPreOrder {
   
    Tree tree;
    
    public AftabPreOrder() {
        tree = new Tree();
        int[] vals = {30, 40, 60, 20, 50, 35, 45};
        for(int i = 0;i<vals.length;i++)
            tree.insert(vals[i]);  
    }
    
    public static void main(String[] args) {
        AftabPreOrder obj = new AftabPreOrder();
       
        String serializeOutput = obj.serialize(obj.tree.root);
        System.out.println("serializeOutput : " + serializeOutput);
        System.out.println("");
        
        System.out.println("DeserializeOutput : ");
        obj.tree.inorder(obj.deserialize(serializeOutput));
    }
    
    
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root== null)
            return "X,";
        
        String data = String.valueOf(root.val) + ",";
        data += serialize(root.left);
        data += serialize(root.right);
        
        return data;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        
        String[] nodes = data.split(",");
        
        int[] i = new int[1];
        return deserializeHelper(nodes, i);
    }
    public TreeNode deserializeHelper(String[] nodes, int[] i)
    {
        if(i[0] == nodes.length || nodes[i[0]].equals("X"))
        {
            i[0]++;
            return null;
        }
            
        TreeNode root = new TreeNode(Integer.valueOf(nodes[i[0]]));
        i[0]++;
        root.left = deserializeHelper(nodes, i);
        root.right = deserializeHelper(nodes, i);
        return root;
    }
    
}
