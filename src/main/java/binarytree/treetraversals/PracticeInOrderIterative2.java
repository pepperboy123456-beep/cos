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
public class PracticeInOrderIterative2 {
    
    TreeNode root;
    
    public static void main(String[] args) {
        PracticeInOrderIterative2 obj = new PracticeInOrderIterative2();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        
        obj.root.right.left = new TreeNode(6);
        
        List<Integer> output = obj.inorderTraversal(obj.root);
        System.out.println(output);
    }
    
    public List<Integer> inorderTraversal(TreeNode root) {
        if(root == null)
            return null;
        
        List<Integer> output = new ArrayList<>();
        
        Stack<TreeNode> toDo = new Stack<>();
        TreeNode current = root;
        while(current != null)
        {
            toDo.add(current);
            current = current.left;
        }

        while(toDo.size() > 0)
        {
            current= toDo.pop();
            output.add(current.val);
            if(current.right != null)
            {
                current = current.right;
                while(current != null)
                {
                    toDo.push(current);
                    current = current.left;
                }                        
            }              
        }
        
        return output;
    }
}
