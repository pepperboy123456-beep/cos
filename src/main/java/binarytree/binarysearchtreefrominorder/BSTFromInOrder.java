/*
 * BSTFromInorder.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.binarysearchtreefrominorder;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class BSTFromInOrder {
    
    public static void main(String[] args) {
        
        /*
         * Aftab : Note : The inorder traversal cannot be constructed by starting from either side, and the min-max
         * method, because, in inorder traversal, the node is in the middle, not the start or end
         */
        BSTFromInOrder obj = new BSTFromInOrder();
        
        int[] a = {10, 20, 30, 40, 50};
        TreeNode root = obj.constructTree(a);
    }
    
    public TreeNode constructTree(int[] a)
    {
        return constructTree(a, 0, a.length-1);
    }
    
    public TreeNode constructTree(int[] a, int low, int high)
    {
        if(low > high)
            return null;
        
        int mid = (low + (high-low)/2);
        
        TreeNode root = new TreeNode(a[mid]);
        root.left = constructTree(a, low, mid-1);
        root.right = constructTree(a, mid+1, high);
        
       return root;
    }
}
