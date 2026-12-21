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
package binarytree.binarytreefrominorderpostorder;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 * http://www.geeksforgeeks.org/construct-a-binary-tree-from-postorder-and-inorder/
 */
public class BTFromInorderPostOrder {
        
    public static void main(String[] args) {
        
        BTFromInorderPostOrder obj = new BTFromInorderPostOrder();
        int[] in = {5, 90, 60, 8, 50, 30, 40, 10, 20};
        int[] post = {90, 5, 8, 60, 30, 10, 20, 40, 50};
        
        TreeNode root = obj.constructTree(in, post);
        System.out.println("hello");
    }
    
    public TreeNode constructTree( int[] in, int[] post )
    {
        int[] i = new int[1];
        i[0] = in.length-1;
        return constructTree(in, post, i, 0, in.length-1);
    }
    
    public TreeNode constructTree( int[] in, int[] post, int[] i, int low, int high )
    {
        if(low > high)
            return null;
        
        if(i[0] < 0)
            return null;
        
        TreeNode root = new TreeNode(post[i[0]]);
        int index = search(in, low, high, post[i[0]]);
        i[0]--;
        root.right = constructTree(in, post, i, index+1, high);
        root.left = constructTree(in, post, i, low, index-1);
        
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
