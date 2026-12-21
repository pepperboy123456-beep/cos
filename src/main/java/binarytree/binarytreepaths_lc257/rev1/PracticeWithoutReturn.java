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
package binarytree.binarytreepaths_lc257.rev1;

import java.util.ArrayList;
import java.util.List;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class PracticeWithoutReturn {
    
    TreeNode root;
    
    public static void main(String[] args) {
        PracticeWithoutReturn obj = new PracticeWithoutReturn();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.right = new TreeNode(5);
        
        System.out.println(obj.binaryTreePaths(obj.root));
    }
    
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> output = new ArrayList<>();
        binaryTreePaths(root, output, "");
        return output;
    }
    
    public void binaryTreePaths(TreeNode root, List<String> output, String path) {
        
        if(root == null)
            return;
        
        if(root.left == null && root.right == null)
        {
            path += root.val;
            output.add(path);
            return;
        }
        
        path += root.val;path += "->";
        binaryTreePaths(root.left, output, path);
        binaryTreePaths(root.right, output, path);
    }
}
