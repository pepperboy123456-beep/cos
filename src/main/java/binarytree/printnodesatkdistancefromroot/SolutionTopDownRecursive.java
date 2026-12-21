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
package binarytree.printnodesatkdistancefromroot;

import java.util.ArrayList;

import binarytree.binarytreerevisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class SolutionTopDownRecursive {
    public static void main(String[] args) {
        SolutionTopDownRecursive obj = new SolutionTopDownRecursive();
        
        TreeNode root = new TreeNode(1);
        
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        
        root.right.left = new TreeNode(6);        
        root.right.right = new TreeNode(7);
        
        root.right.right.left = new TreeNode(8);
        
        root.right.right.left.left = new TreeNode(9);
        root.right.right.left.right = new TreeNode(10);
        
        System.out.println(obj.printNodesAtKDistanceFromRoot(root, 3));
    }
    
    public ArrayList<Integer> printNodesAtKDistanceFromRoot(TreeNode root, int k)
    {
        if(root == null)
            return null;
        
        return printNodesAtKDistanceFromRoot(root, 0, k);
    }
    public ArrayList<Integer> printNodesAtKDistanceFromRoot(TreeNode root, int i, int k)
    {
        if(root == null)
            return null;
        
        if(i == k)
        {
            ArrayList<Integer> output = new ArrayList<Integer>();
            output.add(root.val);
            return output;
        }
        
        else
        {
            ArrayList<Integer> output = new ArrayList<Integer>();
            ArrayList<Integer> left = printNodesAtKDistanceFromRoot(root.left, i+1, k);
            ArrayList<Integer> right = printNodesAtKDistanceFromRoot(root.right, i+1, k);
            if(left != null)
                output.addAll(left);
            if(right != null)
                output.addAll(right);
            return output;
        }
    }
}
