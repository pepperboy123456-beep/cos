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
public class PracticeDiameterOfBinaryTree {
    
    Tree tree;
    
    public PracticeDiameterOfBinaryTree() {
        tree = new Tree();
    }
    
    public static void main(String[] args) {
        
        PracticeDiameterOfBinaryTree obj = new PracticeDiameterOfBinaryTree();
        obj.tree.insert(100);
        obj.tree.insert(50);
        obj.tree.insert(150);
        
        System.out.println(obj.diameterOfBinaryTree(obj.tree.root));
    }
    
    public int diameterOfBinaryTree(TreeNode root) {
        int[] height = new int[1];
        
        diameterOfBinaryTree(root, height);
        
        return height[0];
    }
    public int diameterOfBinaryTree(TreeNode root, int[] maxDiameter) {
        if(root == null)
            return 0;
        
        int left = diameterOfBinaryTree(root.left, maxDiameter);
        int right = diameterOfBinaryTree(root.right, maxDiameter);
        
//        height[0] = Math.max(height[0], left+right+1);
        maxDiameter[0] = Math.max(maxDiameter[0], left+right);//weird +1 not needed by defn. [4,2,1,3] is considered as 3
        
        int heightHere = Math.max(left, right)+1;
        return heightHere;
    }    
}
