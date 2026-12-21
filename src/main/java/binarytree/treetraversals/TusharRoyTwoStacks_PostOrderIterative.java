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
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class TusharRoyTwoStacks_PostOrderIterative {
    
    TreeNode root;
    
    public static void main(String[] args) {
        TusharRoyTwoStacks_PostOrderIterative obj = new TusharRoyTwoStacks_PostOrderIterative();
    
        /*         1
         *      4     3
         *    7      2  5
         */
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
        
        Deque<TreeNode> stack1 = new LinkedList<TreeNode>();
        Deque<TreeNode> stack2 = new LinkedList<TreeNode>();
        stack1.addFirst(root);
        while(!stack1.isEmpty())
        {
            root = stack1.pollFirst();
            if(root.left != null)
            {
                stack1.addFirst(root.left);
            }
            if(root.right != null)
            {
                stack1.addFirst(root.right);
            }
            stack2.addFirst(root);
        }
        while(!stack2.isEmpty())
        {
            output.add(stack2.pop().val);
        }

        return output;
    }
}
