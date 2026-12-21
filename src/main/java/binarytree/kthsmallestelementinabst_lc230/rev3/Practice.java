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
package binarytree.kthsmallestelementinabst_lc230.rev3;

/**
 * @author aftabhassan
 *
 */
public class Practice {

    TreeNode root;
    
    public static void main( String[] args ) {
        Practice obj = new Practice();
        
//        obj.root = new TreeNode(3);
//        
//        obj.root.left = new TreeNode(1);
//        obj.root.right = new TreeNode(4);
//        
//        obj.root.left.right = new TreeNode(2);
        
        obj.root = new TreeNode(4);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(5);
        
        obj.root.left.left = new TreeNode(1);
        obj.root.left.right = new TreeNode(3);
        
        System.out.println(obj.kthSmallest(obj.root, 5));
    }
    
    public int kthSmallest(TreeNode root, int k) {

        int countLeftSubTreePlusSelf = 1 + count(root.left);
        
        if(countLeftSubTreePlusSelf == k)
            return root.val;
        
        else if(k > countLeftSubTreePlusSelf)
            return kthSmallest(root.right, k - countLeftSubTreePlusSelf);
        
        else
            return kthSmallest(root.left, k);        
    }
    
    public int count(TreeNode root)
    {
        if(root == null)
            return 0;
        
        return 1 + count(root.left) + count(root.right);
    }
}
