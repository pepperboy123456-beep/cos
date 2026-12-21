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

import java.util.Arrays;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    TreeNode root;
    
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        obj.root = new TreeNode( -50 );
        
        obj.root.left = new TreeNode( -3 );
        obj.root.right = new TreeNode( 400 );
        
        obj.root.left.left = new TreeNode( 1 );
        obj.root.left.right = new TreeNode( 54 );
        
        obj.root.left.right.left = new TreeNode( -1 );
        obj.root.left.right.right = new TreeNode( -2 );
        
        obj.root.left.right.left.left = new TreeNode( -5 );
        obj.root.left.right.left.right = new TreeNode( -6 );
        
        System.out.println( obj.maxPathSum(obj.root) );
    }
    
    public int maxPathSum(TreeNode root) {
        
        int[] maxVal = new int[1];
        maxVal[0] = Integer.MIN_VALUE;
                
        maxPathSum(root, maxVal);
        
        return maxVal[0];
    }
    // Two things
    // 1. Here, you need to have a maxVal[0] that is continuously updating, because, maybe this is not the path to
    // be taken
    // 2. In the root to leaf, or root to any node, it was not possible to add values, from the left and right,
    // but here node.val + left + right, is perfectly acceptable
    public int maxPathSum(TreeNode root, int[] maxVal) {        
        if(root == null)
            return 0;
        
        int left = maxPathSum(root.left, maxVal);
        int right = maxPathSum(root.right, maxVal);
        
        // root.val - because we have the option to not use all the way till the left node or no
        // left+right+root.val - because, as per the question, it's okay to go through the diameter
        maxVal[0] = max(maxVal[0], left+root.val, right+root.val, root.val, left+right+root.val);
        return Math.max(root.val, Math.max(left, right)+root.val);        
    }
    public int max(int a, int b, int c, int d, int e)
    {
        int[] arr = new int[5];
        arr[0] = a;
        arr[1] = b;
        arr[2] = c;
        arr[3] = d;
        arr[4] = e;
        Arrays.sort(arr);        
        return arr[arr.length-1];
    }
}
