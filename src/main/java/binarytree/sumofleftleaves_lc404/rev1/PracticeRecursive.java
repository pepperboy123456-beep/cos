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
package binarytree.sumofleftleaves_lc404.rev1;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class PracticeRecursive {
    
    TreeNode root;
    
    public static void main(String[] args) {
        PracticeRecursive obj = new PracticeRecursive();
        
        obj.root = new TreeNode(3);
        obj.root.left = new TreeNode(9);
        obj.root.right = new TreeNode(20);
        obj.root.right.left = new TreeNode(15);
        obj.root.right.right = new TreeNode(7);
        
        System.out.println(obj.sumOfLeftLeaves(obj.root));
    }
    
    public int sumOfLeftLeaves(TreeNode root) {
        
        if(root == null)
            return 0;
        
        int left = 0;
        int right = 0;
        
        if(root.left != null)
        {
            if(isRoot(root.left))
                left = root.left.val;
            else
                left = sumOfLeftLeaves(root.left);
        } 
        
        if(root.right != null)
            right = sumOfLeftLeaves(root.right);
        
        return left+right;
    }
    
    public boolean isRoot(TreeNode root)
    {
        return root.left==null && root.right==null;
    }    
}
