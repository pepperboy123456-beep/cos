/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.validatebinarysearchtree_lc98.rev1;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class OptimizedInorderMethod_2 {
    
    TreeNode root;
    
    public static void main(String[] args) {
        OptimizedInorderMethod_2 obj = new OptimizedInorderMethod_2();
        
        /*
         *            10
         *       0          25
         *    -1   21     16   32
         *            
         */
//        obj.root = new TreeNode(10);
//        
//        obj.root.left = new TreeNode(0);
//        obj.root.right = new TreeNode(25);
//        
//        obj.root.left.left = new TreeNode(-1);
//        obj.root.left.right = new TreeNode(21);
//        obj.root.right.left = new TreeNode(16);
//        obj.root.right.right = new TreeNode(32);
        
        /*
         *            10
         *      -10        19
         *    20    0     17
         *            
         */
//        obj.root = new TreeNode(10);
//        
//        obj.root.left = new TreeNode(-10);
//        obj.root.right = new TreeNode(19);
//        
//        obj.root.left.left = new TreeNode(-20);
//        obj.root.left.right = new TreeNode(0);
//        obj.root.right.left = new TreeNode(17);
        
//        /*
//         *   2
//         * 1   3
//         */
        obj.root = new TreeNode(2);
        
        obj.root.left = new TreeNode(1);
        obj.root.right = new TreeNode(3);
        
        /*
         *   1
         * 1
         */
//        obj.root = new TreeNode(1);
//        
//        obj.root.left = new TreeNode(1);
        
        /*
         *   1
         *     1
         */
        obj.root = new TreeNode(1);
        
        obj.root.right = new TreeNode(1);
        
        System.out.println(obj.isValidBST(obj.root));
    }
    
    // https://www.youtube.com/watch?v=MILxfAbIhrE
    public boolean isValidBST(TreeNode root) {
        TreeNode[] prev = new TreeNode[1];
        prev[0] = null;
        return isValidBST(root, prev);
    }
    
    public boolean isValidBST(TreeNode root, TreeNode[] prev) {
        if(root == null)
            return true;
                
        boolean left = isValidBST(root.left, prev);
        if(left == false)
            return false;
        
        if(prev[0] != null && prev[0].val >= root.val)
            return false;
        prev[0] = root;
        
        boolean right = isValidBST(root.right, prev);        
        return right;
    }
}
