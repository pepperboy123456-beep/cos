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
public class Practice2WithoutIntegerArray {
    TreeNode root;
    
    public static void main(String[] args) {
        Practice2WithoutIntegerArray obj = new Practice2WithoutIntegerArray();
        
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
        
        Result result = maxPathSumHelper(root);
        
        return result.globalMax;
    }
    // Two things
    // 1. Here, you need to have a maxVal[0] that is continuously updating, because, maybe this is not the path to
    // be taken
    // 2. In the root to leaf, or root to any node, it was not possible to add values, from the left and right,
    // but here node.val + left + right, is perfectly acceptable
    public Result maxPathSumHelper(TreeNode root) {        
        if(root == null)
            return new Result(0, Integer.MIN_VALUE);
        
        Result left = maxPathSumHelper(root.left);
        Result right = maxPathSumHelper(root.right);
        
        // root.val - because we have the option to not use all the way till the left node or no
        // left+right+root.val - because, as per the question, it's okay to go through the diameter
        // localMax - means it can be used as a part of the answer to extend the above frame
        //            localMax is only working with it's small frame              
        // globalMax- means it's one of the candidate final valid answers
        //           globalMax is working with everything it's seen so far
        //           the left.globalMax, right.globalMax in the 'int globalMax = max(' line is what ensures that
        // localMax knows only about it's children, but not about it's peers, and seniors, whereas, globalMax
        // knows everything - it's level, seniors, juniors 
        int localMax = Math.max(root.val, Math.max(left.localMax, right.localMax)+root.val);
        int globalMax = max(root.val, root.val+left.localMax, root.val+right.localMax, root.val+left.localMax+right.localMax, Math.max(left.globalMax, right.globalMax));
        
        return  new Result(localMax, globalMax);        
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

class Result
{
    int localMax;
    int globalMax;
    
    /**
     * 
     */
    public Result(int localMax, int globalMax) {
        this.localMax = localMax;
        this.globalMax = globalMax;
    }
    
    @Override
    public String toString()
    {
        return "(" + String.valueOf(this.localMax) + "," + String.valueOf(this.globalMax) + ")";
    }
}
