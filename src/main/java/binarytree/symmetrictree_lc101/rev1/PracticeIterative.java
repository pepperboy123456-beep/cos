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
package binarytree.symmetrictree_lc101.rev1;

import java.util.Stack;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class PracticeIterative {
    
    TreeNode root;
    
    public static void main(String[] args) {
        PracticeIterative obj = new PracticeIterative();
       
        obj.root = new TreeNode(2);
        
        obj.root.left = new TreeNode(3);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        obj.root.right.left = new TreeNode(5);
        
        System.out.println(obj.isSymmetric(obj.root));
    }
    
    public boolean isSymmetric(TreeNode root) {
        if(root == null)
            return true;
        
        Stack<TreeNode> toDo = new Stack<>();
        toDo.add(root.left);
        toDo.add(root.right);
                
        while(toDo.size() > 0)
        {
            TreeNode right = toDo.pop();
            TreeNode left = toDo.pop();
            
            if(left == null && right == null)
                continue;
            
            if(left == null || right == null)
                return false;
            
            if(left.val != right.val)
                return false;
            
            toDo.add(left.left);
            toDo.add(right.right);
            
            toDo.add(left.right);
            toDo.add(right.left);
        }
        
        return true;
    }   
}
