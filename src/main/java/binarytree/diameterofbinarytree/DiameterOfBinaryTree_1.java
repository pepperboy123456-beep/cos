/*
 * DiameterOfBinaryTree.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.diameterofbinarytree;

import binarytree.revisit.Tree;
import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 * https://www.youtube.com/watch?v=i9nVJDr4HmA
 * http://www.geeksforgeeks.org/diameter-of-a-binary-tree/
 */
public class DiameterOfBinaryTree_1 {
    
    Tree tree;
    
    public DiameterOfBinaryTree_1() {
        tree = new Tree();
    }
    
    public static void main(String[] args) {
        
        DiameterOfBinaryTree_1 obj = new DiameterOfBinaryTree_1();
        obj.tree.insert(100);
        obj.tree.insert(50);
        obj.tree.insert(150);
        
        System.out.println(obj.diameterOfBinaryTree(obj.tree.root));
    }
    
//    public int diameterOfBinaryTree(TreeNode root)
//    {
//        if(root == null)
//            return 0;
//        
//        int diameterHere = height(root.left) + height(root.right);
//        return Math.max(diameterHere, Math.max(diameterOfBinaryTree(root.left), diameterOfBinaryTree(root.right)));
//    }
//    
//    public int height(TreeNode root)
//    {
//        if(root == null)
//            return 0;
//        
//        return 1 + Math.max(height(root.left), height(root.right));
//    }
    
    public int diameterOfBinaryTree(TreeNode root) {
        int[] diameter = new int[1];
        height(root, diameter);
        return diameter[0];        
    }

    private int height(TreeNode node, int[] diameter) {
        if (node == null) {
            return 0;
        }
        int lh = height(node.left, diameter);
        int rh = height(node.right, diameter);
        diameter[0] = Math.max(diameter[0], lh + rh);
        return 1 + Math.max(lh, rh);
    }
}
