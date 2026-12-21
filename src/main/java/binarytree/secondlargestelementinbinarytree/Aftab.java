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
package binarytree.secondlargestelementinbinarytree;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    
    TreeNode root;
    
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        obj.root = new TreeNode(100);
        
        obj.root.left = new TreeNode(50);
        obj.root.right = new TreeNode(75);
        
        obj.root.left.left = new TreeNode(35);
        obj.root.left.right = new TreeNode(20);
        obj.root.right.left = new TreeNode(15);
        obj.root.right.right = new TreeNode(60);
        
        obj.root.left.left.left = new TreeNode(90);
        obj.root.left.left.right = new TreeNode(1110);
        
        System.out.println(obj.secondLargestElement(obj.root));
    }
    
    public int secondLargestElement(TreeNode root)
    {
        int[] largest = {Integer.MIN_VALUE+1};
        int[] secondLargest = {Integer.MIN_VALUE};
        secondLargestElement(root, largest, secondLargest);
        return secondLargest[0];
    }
    
    public void secondLargestElement(TreeNode root, int[] largest, int[] secondLargest)
    {
        if(root == null)
            return;
        
        if(root.val > largest[0])
        {
            secondLargest[0] = largest[0];
            largest[0] = root.val;
        }
        else if(root.val > secondLargest[0])
        {
            secondLargest[0] = root.val;
        }
        secondLargestElement(root.left, largest, secondLargest);
        secondLargestElement(root.right, largest, secondLargest);
    }
}
