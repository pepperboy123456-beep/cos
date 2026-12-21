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
package binarytree.roottoleafequaltosum;

import java.util.ArrayList;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    
    TreeNode root;
    
    public static void main(String[] args) {
        
        Solution obj = new Solution();
        
        obj.root = new TreeNode(10);
        obj.root.left = new TreeNode(16);
        obj.root.right = new TreeNode(5);
        obj.root.left.right = new TreeNode(-3);
        obj.root.right.left = new TreeNode(6);
        obj.root.right.right = new TreeNode(11);
        obj.root.left.right.left = new TreeNode(3);
        
        System.out.println(obj.findSum(obj.root, 26));
    }
    
    public ArrayList<ArrayList<Integer>> findSum(TreeNode root, int sum)
    {
        if(root == null)
            return null;
            
        if(sum == root.val && root.left == null && root.right == null)
        {
            ArrayList<ArrayList<Integer>> paths = new ArrayList<ArrayList<Integer>>();
            ArrayList<Integer> path = new ArrayList<Integer>(); 
            path.add(root.val);
            paths.add(path);
            return paths;
        }
            
//        if(root.left == null && root.right == null)
//            return null;
        
        ArrayList<ArrayList<Integer>> paths = null;
        ArrayList<ArrayList<Integer>> left = findSum(root.left, sum-root.val);
        ArrayList<ArrayList<Integer>> right = findSum(root.right, sum-root.val);
        addToPath(left, root);
        addToPath(right, root);
        
        if(left != null)
        {
            paths = new ArrayList<ArrayList<Integer>>();
            paths.addAll(left);
        }
            
        if(right != null)
        {
            if(paths == null)
                paths = new ArrayList<ArrayList<Integer>>();
            paths.addAll(right);
        }
            
        return paths;
    }
    
    public void addToPath(ArrayList<ArrayList<Integer>> paths, TreeNode root)
    {
        if(paths != null)
        {
            for(ArrayList<Integer> path : paths)
                path.add(0, root.val);
        }
    }
    
}
