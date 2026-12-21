/*
 * SumOfKElements.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.sumofkelementsinabst.rev1;

/**
 * @author aftabhassan
 * http://www.geeksforgeeks.org/sum-k-smallest-elements-bst/
 */
public class SumOfKElements {
    
    Tree tree;
    
    public SumOfKElements() {
        tree = new Tree();
        int[] a = {100, 50, 150, 25, 75, 125, 175, 12, 37, 6, 15, 5};
        for(int i = 0;i<a.length;i++)
            tree.insert(a[i]);
    }
    
    public static void main(String[] args) {
        SumOfKElements obj = new SumOfKElements();
        
        for(int k = 0;k<20;k++)
            System.out.println(obj.sumOfKElements( k ));
        
//        int k = 3;
//        System.out.println(obj.sumOfKElements( k ));
    }
    
    public int sumOfKElements( int k )
    {
        return sumOfKElementsHelper(tree.root, k);
    }
    
    public int sumOfKElementsHelper( TreeNode root, int k )
    {
        if(root == null)
            return Integer.MAX_VALUE;
            
        if(root.countOfThisElementPlusLeftSubTree == k)
            return root.sumOfThisElementPlusLeftSubTree;
        
        else if(root.countOfThisElementPlusLeftSubTree > k)
            return sumOfKElementsHelper(root.left, k);
        
        else
            return root.sumOfThisElementPlusLeftSubTree + sumOfKElementsHelper(root.right, k-root.countOfThisElementPlusLeftSubTree);
    }
}

class TreeNode
{
    int val;
    TreeNode left;
    TreeNode right;
    int countOfThisElementPlusLeftSubTree;
    int sumOfThisElementPlusLeftSubTree;
    
    public TreeNode( int val ) {
        this.val = val;
        this.left = null;
        this.right = null;
        this.countOfThisElementPlusLeftSubTree = 1;
        this.sumOfThisElementPlusLeftSubTree = val;
    }
    
    @Override
    public String toString()
    {
        return String.valueOf(val);
    }
}

