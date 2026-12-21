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
package binarytree.secondlargestelementinbinarysearchtree;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    
    TreeNode root;
    
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        obj.root = new TreeNode(100);
        
        obj.root.left = new TreeNode(50);
        obj.root.right = new TreeNode(150);
        
        obj.root.left.left = new TreeNode(25);
        obj.root.left.right = new TreeNode(75);
        obj.root.right.left = new TreeNode(125);
//        obj.root.right.right = new TreeNode(175);
        
        obj.root.left.left.left = new TreeNode(12);
        obj.root.right.left.left = new TreeNode(110);
//        obj.root.right.right.left = new TreeNode(160);
        
        obj.root.right.left.left.left = new TreeNode(105);
        obj.root.right.left.left.left.right = new TreeNode(107);
        
        System.out.println(obj.secondLargestElement(obj.root).val);
        System.out.println(obj.findSceondLargest(obj.root).val);
    }
    
    // My implementation based on
    // https://www.glassdoor.com/Interview/Find-the-second-largest-element-in-a-Binary-Search-Tree-QTN_238511.htm
    public TreeNode secondLargestElement(TreeNode root)
    {
        // If tree is null or is single node only, return null (no second largest)
        if (root==null || (root.left==null && root.right==null))
            return null;
        
        // find the right most child
        TreeNode secondLargest = null;
        while(root.right != null)
        {
            secondLargest = root;
            root = root.right;
        }
        
        // if the right most child has no left child, then it's parent is second largest
        if(root.left == null)
            return secondLargest;
        
        // otherwise, left child's rightmost child is the second largest
        else
        {
            // go only one step left, the more left you go, it only keeps getting lesser,
            // so no point going more left
            root = root.left;
            
            // then go rightmost
            while(root.right != null)
                root = root.right;
            secondLargest = root;
            return secondLargest;
        }
    }
    
    // Copied from
    // https://www.glassdoor.com/Interview/Find-the-second-largest-element-in-a-Binary-Search-Tree-QTN_238511.htm
    public TreeNode findSceondLargest(TreeNode root)
    {
        // If tree is null or is single node only, return null (no second largest)
        if (root==null || (root.left==null && root.right==null))
            return null;
        
        TreeNode parent = null, child = root;
        
        // find the right most child
        while (child.right!=null)
        {
            parent = child;
            child = child.right;
        }
        
        // if the right most child has no left child, then it's parent is second largest
        if (child.left==null)
            return parent;
        
        // otherwise, return left child's rightmost child as second largest
        child = child.left;
        while (child.right!=null)
            child = child.right;
        return child;
    }
}
