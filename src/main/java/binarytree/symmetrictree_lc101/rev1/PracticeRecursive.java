/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.symmetrictree_lc101.rev1;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class PracticeRecursive {
    
    TreeNode root;
    
    public static void main(String[] args) {
        PracticeRecursive obj = new PracticeRecursive();
       
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(2);
        
        obj.root.left.left = new TreeNode(3);
        obj.root.left.right = new TreeNode(4);
        obj.root.right.left = new TreeNode(4);
        obj.root.right.right = new TreeNode(3);
        
        System.out.println(obj.isSymmetric(obj.root));
    }
    
    public boolean isSymmetric(TreeNode root) {
        
        if(root == null)
            return true;
        
        return isSymmetric(root.left, root.right);
    }   
    
    public boolean isSymmetric(TreeNode rootLeft, TreeNode rootRight) {
        
        if(rootLeft == null && rootRight == null)
            return true;
        
        if(rootLeft == null || rootRight == null)
            return false;
        
        return ( (rootLeft.val == rootRight.val) && isSymmetric(rootLeft.left, rootRight.right) && isSymmetric(rootLeft.right, rootRight.left) ); 
    }   
}
