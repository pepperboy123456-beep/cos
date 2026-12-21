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
package binarytree.numberjustgreaterthankey;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    
    TreeNode root;
    
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        obj.root = new TreeNode(50);
        
        obj.root.left = new TreeNode(30);
        obj.root.right = new TreeNode(90);
        
        obj.root.left.left = new TreeNode(10);
        obj.root.right.left = new TreeNode(70);
        obj.root.right.right = new TreeNode(100);
        
        System.out.println(obj.numberJustGreaterThan(obj.root, 100000));
    }
    
    public int numberJustGreaterThan(TreeNode root, int key)
    {
        if(root == null)
            return Integer.MAX_VALUE;
        
        if(root.val <= key)
            return numberJustGreaterThan(root.right, key);
        else
            return Math.min(root.val, numberJustGreaterThan(root.left, key));
    }
    
}
