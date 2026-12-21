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
public class PracticePreOrderIterative2 {
    
    TreeNode root;
    
    public static void main(String[] args) {
        PracticePreOrderIterative2 obj = new PracticePreOrderIterative2();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        
        obj.root.right.left = new TreeNode(6);
        
        List<Integer> output = obj.preOrderTraversal(obj.root);
        System.out.println(output);
    }
    
    public List<Integer> preOrderTraversal(TreeNode root) {
        
        if(root == null)
            return null;
        List<Integer> output = new ArrayList<>();
        
        Stack<TreeNode> toDo = new Stack<>();
        toDo.add(root);
        while(toDo.size() > 0)
        {
            TreeNode current = toDo.pop();
            output.add(current.val);
            if(current.right != null)
                toDo.add(current.right);
            if(current.left != null)
                toDo.add(current.left);
        }
        
        return output;
    }
}
