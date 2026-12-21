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
public class KthSmallestElementsInBST {
    
    Tree tree;
    
    public KthSmallestElementsInBST() {
        tree = new Tree();
        int[] a = {100, 50, 150, 25, 75, 125, 175, 12, 37, 6, 15, 5};
        for(int i = 0;i<a.length;i++)
            tree.insert(a[i]);
    }
    
    public static void main(String[] args) {
        KthSmallestElementsInBST obj = new KthSmallestElementsInBST();
        
        for(int k = 0;k<20;k++)
            System.out.println(obj.kthSmallestElement( k ));
       
    }
    
    public int kthSmallestElement( int k )
    {
        return kthSmallestElementsHelper(tree.root, k);
    }
    
    public int kthSmallestElementsHelper( TreeNode root, int k )
    {
        if(root == null)
            return Integer.MAX_VALUE;
            
        if(root.countOfThisElementPlusLeftSubTree == k)
            return root.val;
        
        else if(root.countOfThisElementPlusLeftSubTree > k)
            return kthSmallestElementsHelper(root.left, k);
        
        else
            return kthSmallestElementsHelper(root.right, k-root.countOfThisElementPlusLeftSubTree);
    }
}
