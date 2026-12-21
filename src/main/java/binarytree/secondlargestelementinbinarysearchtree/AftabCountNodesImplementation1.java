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
package binarytree.secondlargestelementinbinarysearchtree;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class AftabCountNodesImplementation1 {
    
    TreeNode root;
    
    public static void main(String[] args) {
        AftabCountNodesImplementation1 obj = new AftabCountNodesImplementation1();
        
        obj.root = new TreeNode(100);
        
        obj.root.left = new TreeNode(50);
        obj.root.right = new TreeNode(150);
        
        obj.root.left.left = new TreeNode(25);
        obj.root.left.right = new TreeNode(75);
        obj.root.right.left = new TreeNode(125);
        obj.root.right.right = new TreeNode(175);
        
        obj.root.left.left.left = new TreeNode(12);
        
        System.out.println(obj.secondLargestElement(obj.root));
    }
    
    /*
     * Traversing the tree in reverse inorder, and finding the second element
     * cuz we want the second largest element
     * 
     * http://www.geeksforgeeks.org/second-largest-element-in-binary-search-tree-bst/
     * http://www.geeksforgeeks.org/kth-largest-element-in-bst-when-modification-to-bst-is-not-allowed/
     */
//    public int secondLargestElement(TreeNode root)
//    {
//        int[] count = new int[1];
//        int[] output = new int[1];
//        secondLargestElement(root, count, output);
//        return output[0];
//    }
//    public void secondLargestElement(TreeNode root, int[] count, int[] output)
//    {
//        if(root == null)
//            return;
//        
//        secondLargestElement(root.right, count, output);
//        count[0]++;
//        if(count[0] == 2)
//        {
//            output[0] = root.val;
//            return;
//        }
//        secondLargestElement(root.left, count, output);
//    }
    
    public int secondLargestElement(TreeNode root)
    {
        int[] count = new int[1];
        return secondLargestElement(root, count);
    }
    public Integer secondLargestElement(TreeNode root, int[] count)
    {
        if(root == null)
            return null;
        
        Integer right = secondLargestElement(root.right, count);
        count[0]++;
        if(count[0] == 2)
        {
            return root.val;
        }
        Integer left = secondLargestElement(root.left, count);
        
        if(left == null && right == null)
            return null;
        return left!=null?left:right;
    }
    
}
