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
public class RootToAnyNode {
    int maxValue;
    TreeNode root;
    
    public static void main(String[] args) {
        RootToAnyNode obj = new RootToAnyNode();
        
        obj.insert();
        
        // since you want the root to be there or sure. Otherwise, you can have a case like
        //   -50
        // 5      6
        // so 6 would be the answer
        System.out.println(-50 + Math.max(obj.maxPathSum(obj.root.left), obj.maxPathSum(obj.root.right)));
    }
    
    public int maxPathSum(TreeNode node) {
        
        if(node == null)
            return 0;
        
        int left = maxPathSum(node.left);
        int right = maxPathSum(node.right);
        
        // having node.val in the options is the main difference, it's okay to leave out the left
        // sub-tree or the right sub-tree or both
        return max(node.val, node.val+left, node.val+right);
    }
    
    public void insert()
    {
        //Graph 1
      root = new TreeNode( -50 );
      
      root.left = new TreeNode( -3 );
      root.right = new TreeNode( 4 );
      
      root.left.left = new TreeNode( 1 );
      root.left.right = new TreeNode( 20 );
      
      root.left.right.left = new TreeNode( -1 );
      root.left.right.right = new TreeNode( -2 );
    }
    
    public int max(int a, int b, int c)
    {
        int[] arr = new int[3];
        arr[0] = a;arr[1] = b;arr[2] = c;
        Arrays.sort(arr);
        return arr[arr.length-1];
    }
}
