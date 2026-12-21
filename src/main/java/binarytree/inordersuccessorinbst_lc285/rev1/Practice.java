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
package binarytree.inordersuccessorinbst_lc285.rev1;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 * 
 */
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Practice {
 
    public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
        
        if(root == null || p == null)
            return null;
        
        TreeNode inorderSuccessor = null;
        while(root != p)
        {
            if(p.val <= root.val)
            {
                inorderSuccessor = root;
                root = root.left;
            }
            else
            {
                root = root.right;
            }
        }
        
        if(root.right != null)
        {
            inorderSuccessor = root.right;
            while(inorderSuccessor.left != null)
                inorderSuccessor = inorderSuccessor.left;
        }
        
        return inorderSuccessor;
    }
}
