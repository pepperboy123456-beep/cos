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
package binarytree.longestconsecutivesequence_lc298;

import java.util.Arrays;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class n2 {
    public static void main(String[] args) {
        
    }
    
    public int longestConsecutive(TreeNode node) {
        
        if(node == null)
            return 0;
        
        int left = longestConsecutive(node.left);
        int current = helper(node);
        int right = longestConsecutive(node.right);
        
        int[] a = {left, current, right};
        Arrays.sort(a);
        
        return a[a.length-1];
    }
    
    public int helper(TreeNode node)
    {
        if(node == null)
            return 0;
        
        int left = 0;
        int right = 0;
        
        if( node.left != null && node.left.val==(node.val+1) )
            left = helper(node.left);
            
        if( node.right != null && node.right.val==(node.val+1) )
            right = helper(node.right);
                
        return Math.max(left, right) + 1;
    }
}
