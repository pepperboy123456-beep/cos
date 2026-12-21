/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.treetraversals;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class PracticeLevelOrderIterative {
    
    TreeNode root;
    
    public static void main(String[] args) {
        PracticeLevelOrderIterative obj = new PracticeLevelOrderIterative();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(4);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(7);
        obj.root.right.left = new TreeNode(2);
        obj.root.right.right = new TreeNode(5);
        
        List<Integer> output = obj.levelOrderTraversal(obj.root);
        System.out.println(output);
    }
    
    public List<Integer> levelOrderTraversal(TreeNode root) {
        
        List<Integer> output = new ArrayList<>();
        if(root == null)
            return output;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while(queue.size() > 0)
        {
            TreeNode current = queue.poll();
            output.add(current.val);
            if(current.left != null)
                queue.add(current.left);
            if(current.right != null)
                queue.add(current.right);
        }

        return output;
    }
}
