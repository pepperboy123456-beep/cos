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
public class TusharRoyOneStack_PostOrderIterative {
    
    TreeNode root;
    
    public static void main(String[] args) {
        TusharRoyOneStack_PostOrderIterative obj = new TusharRoyOneStack_PostOrderIterative();
    
        /*         1
         *      2     3
         *    4   5  6
         */
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        
        obj.root.right.left = new TreeNode(6);
        
        List<Integer> output = obj.postOrderTraversal(obj.root);
        System.out.println(output);
    }
    
    public List<Integer> postOrderTraversal(TreeNode root) {
        
        List<Integer> output = new ArrayList<>();
        if(root == null)
            return output;
        
        TreeNode current = root;
        Deque<TreeNode> stack = new LinkedList<>();
        while(current != null || !stack.isEmpty())
        {
            if(current != null)
            {
                stack.addFirst(current);
                current = current.left;
            }
            else
            {
                TreeNode temp = stack.peek().right;
                if (temp == null)
                {
                    temp = stack.poll();
                    output.add(temp.val);
                    while (!stack.isEmpty() && temp == stack.peek().right)
                    {
                        temp = stack.poll();
                        output.add(temp.val);
                    }
                }
                else
                {
                    current = temp;
                }
            }
        }
        return output;
    }
}
