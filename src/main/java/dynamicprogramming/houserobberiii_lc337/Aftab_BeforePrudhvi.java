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
public class Aftab_BeforePrudhvi {
    
    TreeNode root;
    
    public static void main(String[] args) {
        
        Aftab_BeforePrudhvi obj = new Aftab_BeforePrudhvi();
        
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
    
    // https://stackoverflow.com/questions/44740011/runtime-complexity-of-recursive-binarytree-traversal
    public int rob(TreeNode root) {
        return rob(root, false);
    }
    
    public int rob(TreeNode root, boolean previousStateUsed) {
       
        if(root == null)
            return 0;
            
        if(root.left == null && root.right == null)
        {
            if(previousStateUsed == true)
                return 0;
            return root.val;
        }
                
        if(previousStateUsed == true)
        {
            int leftSumIfCurrentIsNotUsed = rob(root.left, false);
            int rightSumIfCurrentIsNotUsed = rob(root.right, false);
            return leftSumIfCurrentIsNotUsed + rightSumIfCurrentIsNotUsed;
        }
        else
        {
            int leftSumIfCurrentIsNotUsed = rob(root.left, false);
            int rightSumIfCurrentIsNotUsed = rob(root.right, false);
            int leftSumIsCurrentIsUsed = rob(root.left, true); 
            int rightSumIfCurrentIsUsed = rob(root.right, true);
            return Math.max(leftSumIfCurrentIsNotUsed + rightSumIfCurrentIsNotUsed, leftSumIsCurrentIsUsed + rightSumIfCurrentIsUsed + root.val);
        }
       
    }
}
