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
public class PracticeIterative {
    public static void main(String[] args) {
        Tree tree = new Tree();
        
//        int[] a = {15, 25, 30, 50, 60, 75, 80, 100, 120, 125, 140, 150, 160, 175, 180};
        int[] a = {1, 2};
        for(int i = 0;i<a.length;i++)
            tree.insert(a[i]);
                
        PracticeIterative obj = new PracticeIterative();
        
        System.out.println(obj.closestValue(tree.root, 3.23));       
    }
    
    public int closestValue(TreeNode root, double target) {
        int closest = root.val;
        
        while(root != null)
        {
            if(Math.abs(root.val-target) < Math.abs(closest-target))
                closest = root.val;
            
            if(root.val == target)
                break;
            
            else if(root.val < target)
                root = root.right;
            
            else
                root = root.left;
        }
        
        return closest;
    }
}
