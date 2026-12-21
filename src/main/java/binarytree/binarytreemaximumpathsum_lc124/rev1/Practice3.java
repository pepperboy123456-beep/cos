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
package binarytree.binarytreemaximumpathsum_lc124.rev1;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Practice3 {
    TreeNode root;
    
    public static void main(String[] args) {
        Practice3 obj = new Practice3();
        
        obj.root = new TreeNode( -50 );
        
        obj.root.left = new TreeNode( -3 );
        obj.root.right = new TreeNode( 400 );
        
        obj.root.left.left = new TreeNode( 1 );
        obj.root.left.right = new TreeNode( 54 );
        
        obj.root.left.right.left = new TreeNode( -1 );
        obj.root.left.right.right = new TreeNode( -2 );
        
        obj.root.left.right.left.left = new TreeNode( -5 );
        obj.root.left.right.left.right = new TreeNode( -6 );
        
        System.out.println(obj.maxPathSum(obj.root));
    }
    
    public int maxPathSum(TreeNode root) {
        int[] maxSum = new int[1];
        maxSum[0] = Integer.MIN_VALUE;
        
        maxPathSum(root, maxSum);
        return maxSum[0];
    }    
    public int maxPathSum(TreeNode root, int[] maxSum) {
        if(root == null)
            return 0;
        
        int left = Math.max(0, maxPathSum(root.left, maxSum));
        int right = Math.max(0, maxPathSum(root.right, maxSum));
        maxSum[0] = Math.max(maxSum[0], left+right+root.val);
        
        return Math.max(left, right) + root.val;
    }   
}

