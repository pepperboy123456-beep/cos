/*
 * Easy.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.maximumdepthofbinarytree_lc104.rev1;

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
public class Practice2_WhyWouldYouDoThis_Complicated {
    
    public int maxDepth(TreeNode root) {
        if(root == null)
            return 0;
        
        return maxDepthHelper(root);
    }
    
    public int maxDepthHelper(TreeNode root) {               
        if(root.left == null && root.right == null)
            return 1;
        
        if(root.left == null)
            return maxDepthHelper(root.right) + 1;
        
        else if(root.right == null)
            return maxDepthHelper(root.left) + 1;
        
        return Math.max(maxDepthHelper(root.right), maxDepthHelper(root.left)) + 1;
    }
}
