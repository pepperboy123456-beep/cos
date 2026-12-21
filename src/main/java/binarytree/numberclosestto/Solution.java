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
package binarytree.numberclosestto;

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
        
        System.out.println(obj.numberClosestTo(obj.root, 1));
    }
    
    public TreeNode numberClosestTo(TreeNode root, int key)
    {
        if(root == null)
            return null;
        
        if(root.val == key)
        {
            return root;
        }
        // no point searching left, since this is already greater, so search only right
        else if(root.val < key)
        {
            TreeNode current = root;
            TreeNode rightOfCurrent = numberClosestTo(root.right, key);
            if(rightOfCurrent == null || Math.abs(current.val-key) < Math.abs(rightOfCurrent.val-key))
                return current;
            return rightOfCurrent;
        }
        // no point searching right, since this is already greater, so search only left
        else
        {
            TreeNode current = root;
            TreeNode leftOfCurrent = numberClosestTo(root.left, key);
            if(leftOfCurrent == null || Math.abs(current.val-key) < Math.abs(leftOfCurrent.val-key))
                return current;
            return leftOfCurrent;
        }
    }
    
}
