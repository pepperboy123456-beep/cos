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
package binarytree.subtreeofanothertree_lc572.rev1;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    
    TreeNode root1;
    TreeNode root2;
    
    public static void main(String[] args) {
        
        Aftab obj = new Aftab();
        
        // TREE 1
        /* Construct the following tree
              26
             /   \
            10     3
           /    \     \
          4      6      3
           \
            30  */
           
        obj.root1 = new TreeNode(26);
        obj.root1.right = new TreeNode(3);
        obj.root1.right.right = new TreeNode(3);
        obj.root1.left = new TreeNode(10);
        obj.root1.left.left = new TreeNode(4);
        obj.root1.left.left.right = new TreeNode(30);
        obj.root1.left.right = new TreeNode(6);
  
        // TREE 2
        /* Construct the following tree
           10
         /    \
         4      6
          \
          30  */
           
        obj.root2 = new TreeNode(10);
        obj.root2.right = new TreeNode(6);
        obj.root2.left = new TreeNode(4);
        obj.root2.left.right = new TreeNode(30);
        
        System.out.println(obj.isSubtree(obj.root1, obj.root2));
    }
    
    public boolean isSubtree(TreeNode s, TreeNode t) {
        
        if(s == null)
            return false;
        
        return isSubtreeHelper(s, t) || isSubtree(s.left, t ) || isSubtree(s.right, t);
    }
    
    public boolean isSubtreeHelper(TreeNode s, TreeNode t) {
        if(s == null && t == null)
            return true;
        
        if(s == null || t== null)
            return false;
        
        return (t.val == s.val) && isSubtreeHelper(s.left, t.left) && isSubtreeHelper(s.right, t.right);
    }
}
