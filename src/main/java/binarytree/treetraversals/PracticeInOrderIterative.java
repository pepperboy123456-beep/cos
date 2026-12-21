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
import java.util.List;
import java.util.Stack;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class PracticeInOrderIterative {
    
    TreeNode root;
    
    public static void main(String[] args) {
        PracticeInOrderIterative obj = new PracticeInOrderIterative();
        
        obj.root = new TreeNode(1);
        
        obj.root.right = new TreeNode(2);
        obj.root.right.left = new TreeNode(3);
        
        List<Integer> output = obj.inorderTraversal(obj.root);
        System.out.println(output);
    }
    
    public List<Integer> inorderTraversal(TreeNode root) {
        
        List<Integer> output = new ArrayList<>();
        if(root == null)
            return output;
        
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;
        while(current!=null || stack.size() > 0)
        {
            while(current != null)
            {
                stack.add(current);
                current = current.left;
            }
            current = stack.pop();
            output.add(current.val);
            current = current.right;            
        }

        return output;
    }
}
