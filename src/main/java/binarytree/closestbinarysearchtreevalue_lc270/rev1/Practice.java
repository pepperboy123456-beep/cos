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
public class Practice {
    public static void main(String[] args) {
        Tree tree = new Tree();
        
//        int[] a = {15, 25, 30, 50, 60, 75, 80, 100, 120, 125, 140, 150, 160, 175, 180};
        int[] a = {1};
        for(int i = 0;i<a.length;i++)
            tree.insert(a[i]);
                
        Practice obj = new Practice();
        
        System.out.println(obj.closestValue(tree.root, 3.23));
       
    }
    
    public int closestValue(TreeNode root, double target) {
        Integer[] closestVal = new Integer[1];
        closestValue(root, target, closestVal);
        
        return closestVal[0];
    }
    public void closestValue(TreeNode root, double target, Integer[] closestVal) {        
        if(root == null)
            return;
        
        if(closestVal[0]==null || (Math.abs(root.val-target) < Math.abs(closestVal[0]-target)))
            closestVal[0] = root.val;
        
        if(root.val < target)
            closestValue(root.right, target, closestVal);
        
        else if(root.val > target)
            closestValue(root.left, target, closestVal);            
    }
}
