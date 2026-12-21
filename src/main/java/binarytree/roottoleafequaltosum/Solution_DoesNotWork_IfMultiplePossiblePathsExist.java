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
public class Solution_DoesNotWork_IfMultiplePossiblePathsExist {
    
    TreeNode root;
    
    public static void main(String[] args) {
        
        Solution_DoesNotWork_IfMultiplePossiblePathsExist obj = new Solution_DoesNotWork_IfMultiplePossiblePathsExist();
        
//        obj.root = new TreeNode(10);
//        obj.root.left = new TreeNode(16);
//        obj.root.right = new TreeNode(5);
//        obj.root.left.right = new TreeNode(-3);
//        obj.root.right.left = new TreeNode(6);
//        obj.root.right.right = new TreeNode(11);
        
        obj.root = new TreeNode(10);
        obj.root.left = new TreeNode(16);
        obj.root.right = new TreeNode(16);
        
        System.out.println(obj.findSum(obj.root, 26));
    }
    
    public ArrayList<Integer> findSum(TreeNode root, int sum)
    {
        ArrayList<Integer> path = new ArrayList<Integer>();
        boolean pathExists = findSum(root, sum, path);
                
        return (pathExists == true)?path:null;
    }
    
    public boolean findSum(TreeNode root, int sum, ArrayList<Integer> path)
    {
        if(root == null)
            return false;
        
        if(sum == root.val && root.left == null && root.right == null)
        {
            path.add(0, root.val);
            return true;
        }
            
        // Wrong
        boolean left = findSum(root.left, sum-root.val, path);
        boolean right = findSum(root.right, sum-root.val, path);
        if(left == true || right == true)
        
        // Correct - Tushar Roy
//        if(findSum(root.left, sum-root.val, path) || findSum(root.right, sum-root.val, path))
        {
            path.add(0, root.val);
            return true;
        }
        
        return false;
    }
}
