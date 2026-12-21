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
import java.util.HashSet;
import java.util.List;
import java.util.Stack;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class PracticePostOrderIterative {
    
    TreeNode root;
    
    public static void main(String[] args) {
        PracticePostOrderIterative obj = new PracticePostOrderIterative();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(4);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(7);
        obj.root.right.left = new TreeNode(2);
        obj.root.right.right = new TreeNode(5);
        
        List<Integer> output = obj.postOrderTraversal(obj.root);
        System.out.println(output);
    }
    
    public List<Integer> postOrderTraversal(TreeNode root) {
        
        List<Integer> output = new ArrayList<>();
        if(root == null)
            return output;
        
        HashSet<TreeNode> visited = new HashSet<>();
        visited.add(root);
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);
        TreeNode current = null;
        while(stack.size() > 0)
        {
            current = stack.peek();
            if(current.left != null && !visited.contains(current.left))
            {
                stack.push(current.left);
            }
            else if(current.right != null && !visited.contains(current.right))
            {
                stack.push(current.right);
            }
            else
            {
                stack.pop();
                output.add(current.val);
                visited.add(current);
            }
        }

        return output;
    }
}
