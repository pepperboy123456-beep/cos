/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.closestbinarysearchtreevalue_lc270.rev1;

import binarytree.revisit.Tree;
import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Practice2 {
    public static void main(String[] args) {
        Tree tree = new Tree();
        
//        int[] a = {15, 25, 30, 50, 60, 75, 80, 100, 120, 125, 140, 150, 160, 175, 180};
        int[] a = {1, 2};
        for(int i = 0;i<a.length;i++)
            tree.insert(a[i]);
                
        Practice2 obj = new Practice2();
        
        System.out.println(obj.closestValue(tree.root, 3.23));
       
    }
    
    public int closestValue(TreeNode root, double target) {
       Integer val = closestValueHelper(root, target);
       
       return val;
    }
    public Integer closestValueHelper(TreeNode root, double target) {
        if(root == null)
            return null;
        
        if(root.val > target)
        {
            Integer left = closestValueHelper(root.left, target);
            return (left==null)?root.val:(Math.abs(root.val-target)<Math.abs(left-target))?root.val:left;                
        }
            
        else if(root.val < target)
        {
            Integer right = closestValueHelper(root.right, target);
            return (right==null)?root.val:(Math.abs(root.val-target)<Math.abs(right-target))?root.val:right;
        }
            
        else
            return root.val;                
    }
}
