/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.roottoleafhighestsum;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    
    TreeNode root;
    
    public static void main(String[] args) {
        
        Aftab obj = new Aftab();
        
        /*
         *            0
                  /      \
               1          2
              / \       /   \ 
           3     4     5     6 
         */
        obj.root = new TreeNode(0);
        
        obj.root.left = new TreeNode(1);
        obj.root.right = new TreeNode(2);
        
        obj.root.left.left = new TreeNode(3);
        obj.root.left.right = new TreeNode(4);
        
        obj.root.right.left = new TreeNode(5);
        obj.root.right.right = new TreeNode(6);
      
        System.out.println(obj.sum(obj.root));
    }
    
    public int sum(TreeNode root)
    {
        if(root == null)
            return 0;
        
        int left = sum(root.left);
        int right = sum(root.right);
        return Math.max(left, right) + root.val;
    }
}
