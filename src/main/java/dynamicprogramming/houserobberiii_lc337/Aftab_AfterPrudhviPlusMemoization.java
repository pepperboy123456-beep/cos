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

import java.util.Hashtable;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Aftab_AfterPrudhviPlusMemoization {
    
    TreeNode root;
    
    public static void main(String[] args) {
        
        Aftab_AfterPrudhviPlusMemoization obj = new Aftab_AfterPrudhviPlusMemoization();
        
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
        return rob(root, new Hashtable<>());
    }
    
    public int rob(TreeNode root, Hashtable<TreeNode, Integer> dp) {
        
        if(root == null)
            return 0;
        
        if(dp.containsKey(root))
            return dp.get(root);
        
        int currentIncluded = (root.left!=null?rob(root.left.left):0) + (root.left!=null?rob(root.left.right):0) + (root.right!=null?rob(root.right.left):0) + (root.right!=null?rob(root.right.right):0) + root.val;
        int currentNotIncluded = rob(root.left) + rob(root.right) + 0;
        
        dp.put(root, Math.max(currentIncluded, currentNotIncluded));
        return dp.get(root);
    }
}
