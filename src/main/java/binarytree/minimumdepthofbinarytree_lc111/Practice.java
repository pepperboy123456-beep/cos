/*
 * Practice.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.minimumdepthofbinarytree_lc111;

import binarytree.binarytreerevisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        
    }

    public int minDepth(TreeNode root) {
        if(root == null)
            return 0;
        
        return minDepthHelper(root);
    }
    
    public int minDepthHelper(TreeNode root) {
       
        if(root.left == null && root.right == null)
            return 1;
        
        if(root.left == null)
            return minDepthHelper(root.right) + 1;
        
        else if(root.right == null)
            return minDepthHelper(root.left) + 1;
        
        return Math.min(minDepthHelper(root.right), minDepthHelper(root.left)) + 1;
    }
}
