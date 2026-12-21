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
package binarytree.binarysearchtreefrompostorder;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class BSTFromPostOrder {
    
    public static void main(String[] args) {
        
        BSTFromPostOrder obj = new BSTFromPostOrder();
        
        /*          30 
         *      10       40
         *        20       50 
         * 
         */
        int[] a = {20, 10, 50, 40, 30};
        TreeNode root = obj.constructTree(a);
        System.out.println("hello");
    }
    
    public TreeNode constructTree(int[] a)
    {
        int[] i = new int[1];
        i[0] = a.length-1;
        return constructTree(a, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
    
    public TreeNode constructTree(int[] a, int[] i, int min, int max)
    {
        if(i[0] == -1)
            return null;
        
        if(a[i[0]] < min || a[i[0]] > max)
            return null;
        
        TreeNode root = new TreeNode(a[i[0]]);i[0]--;
        
        root.right = constructTree(a, i, a[i[0]+1], max);
        root.left = constructTree(a, i, min, a[i[0]+1]);
        
        return root;
    }
}
