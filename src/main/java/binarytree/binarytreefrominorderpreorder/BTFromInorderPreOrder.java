/*
 * BTFromInorderPreOrder.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.binarytreefrominorderpreorder;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 * http://www.geeksforgeeks.org/construct-tree-from-given-inorder-and-preorder-traversal/
 */
public class BTFromInorderPreOrder {
        
    public static void main(String[] args) {
        
        BTFromInorderPreOrder obj = new BTFromInorderPreOrder();
        int[] in = {5, 90, 60, 8, 50, 30, 40, 10, 20};
        int[] pre = {50, 60, 5, 90, 8, 40, 30, 20, 10};
        
        TreeNode root = obj.constructTree(in, pre);
        System.out.println("hello");
    }
    
    public TreeNode constructTree( int[] in, int[] pre )
    {
        int[] i = new int[1];
        return constructTree(in, pre, i, 0, in.length-1);
    }
    
    public TreeNode constructTree( int[] in, int[] pre, int[] i, int low, int high )
    {
        if(low > high)
            return null;
        
//        if(i[0] == in.length)
//            return null;
        
        TreeNode root = new TreeNode(pre[i[0]]);
        int index = search(in, low, high, pre[i[0]]);
        i[0]++;
        root.left = constructTree(in, pre, i, low, index-1);
        root.right = constructTree(in, pre, i, index+1, high);
        
        return root;
    }
    
    public int search(int[] a, int low, int high, int key)
    {
        for(int i = low;i<=high;i++)
        {
            if(a[i] == key)
                return i;
        }
        return -1;//this will never be encountered
    }
}
