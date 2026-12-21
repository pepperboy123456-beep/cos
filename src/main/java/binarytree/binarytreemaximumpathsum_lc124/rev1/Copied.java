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
public class Copied {
    int maxValue;
    TreeNode root;
    
    public static void main(String[] args) {
        Copied obj = new Copied();
        
        obj.insert();
        System.out.println(obj.maxPathSum(obj.root));
    }
    
    public int maxPathSum(TreeNode root) {
        maxValue = Integer.MIN_VALUE;
        maxPathDown(root);
        return maxValue;
    }
    
    private int maxPathDown(TreeNode node) {
        if (node == null) return 0;
        int left = Math.max(0, maxPathDown(node.left));//do you want the left
        int right = Math.max(0, maxPathDown(node.right));//do you want the right
        maxValue = Math.max(maxValue, left + right + node.val);//do you want the whole thing at all
        return Math.max(left, right) + node.val;
    }
    
    public void insert()
    {
//        Graph 2
        root = new TreeNode( -3 );
        
//        root.left = new TreeNode( -3 );
//        root.right = new TreeNode( 400 );
//        
//        root.left.left = new TreeNode( 1 );
//        root.left.right = new TreeNode( 54 );
//        
//        root.left.right.left = new TreeNode( -1 );
//        root.left.right.right = new TreeNode( -2 ); 
    }
}
