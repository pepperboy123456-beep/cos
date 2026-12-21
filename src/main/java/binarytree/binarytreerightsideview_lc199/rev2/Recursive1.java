/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.binarytreerightsideview_lc199.rev2;

import java.util.ArrayList;
import java.util.List;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Recursive1 {
    
    TreeNode root;
    
    public static void main(String[] args) {
        Recursive1 obj = new Recursive1();
        
//          1            <---
//        /   \
//       2     3         <---
//        \     \
//         5     4       <---
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.right = new TreeNode(5);
        obj.root.right.right = new TreeNode(4);
        
        obj.root.left.right.left = new TreeNode(6);
        
        System.out.println(obj.rightSideView(obj.root));
    }
    
    public List<Integer> rightSideView(TreeNode root) {
        
        List<Integer> output = new ArrayList<Integer>();
        
        rightSideView(root, 0, output, new ArrayList<Integer>());
        
        return output;
    }
    
    public void rightSideView(TreeNode root, int level, List<Integer> output, List<Integer> visitedLevels) {
        
        if(root == null)
            return;
        
        if(!visitedLevels.contains(level))
        {
            visitedLevels.add(level);
            output.add(root.val);
        }
            
        rightSideView(root.right, level+1, output, visitedLevels);
        rightSideView(root.left, level+1, output, visitedLevels);
    }
}
