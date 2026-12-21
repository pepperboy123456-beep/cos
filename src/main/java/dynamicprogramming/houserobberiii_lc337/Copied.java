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
package dynamicprogramming.houserobberiii_lc337;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 * 
 */
public class Copied {
    
    TreeNode root;
    
    public static void main(String[] args) {
        
        Copied obj = new Copied();
        
//        /*
//         *            0
//                  /      \
//               1          2
//              / \       /   \ 
//           3     4     5     6 
//         */
//        obj.root = new TreeNode(0);
//        
//        obj.root.left = new TreeNode(1);
//        obj.root.right = new TreeNode(2);
//        
//        obj.root.left.left = new TreeNode(3);
//        obj.root.left.right = new TreeNode(4);
//        
//        obj.root.right.left = new TreeNode(5);
//        obj.root.right.right = new TreeNode(6);
        
        /*
         *           3
                    / \
                   2   3
                    \   \ 
                     3   1
         */
        obj.root = new TreeNode(3);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.right = new TreeNode(3);
        obj.root.right.right = new TreeNode(1);
      
        System.out.println(obj.rob(obj.root));
    }
    
    public int rob(TreeNode root) {
        if (root == null) return 0;
        
        int val = 0;
        
        if (root.left != null) {
            val += rob(root.left.left) + rob(root.left.right);
        }
        
        if (root.right != null) {
            val += rob(root.right.left) + rob(root.right.right);
        }
        
        return Math.max(val + root.val, rob(root.left) + rob(root.right));
    }
}
