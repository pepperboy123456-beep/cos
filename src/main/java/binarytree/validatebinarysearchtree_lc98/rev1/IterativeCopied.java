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
package binarytree.validatebinarysearchtree_lc98.rev1;

import java.util.Deque;
import java.util.LinkedList;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class IterativeCopied {
    
    TreeNode root;
    
    public static void main(String[] args) {
        IterativeCopied obj = new IterativeCopied();
        
        /*
         *            10
         *       0          25
         *    -1   21     16   32
         *            
         */
//        obj.root = new TreeNode(10);
//        
//        obj.root.left = new TreeNode(0);
//        obj.root.right = new TreeNode(25);
//        
//        obj.root.left.left = new TreeNode(-1);
//        obj.root.left.right = new TreeNode(21);
//        obj.root.right.left = new TreeNode(16);
//        obj.root.right.right = new TreeNode(32);
        
        /*
         *            10
         *      -10        19
         *    20    0     17
         *            
         */
        obj.root = new TreeNode(10);
        
        obj.root.left = new TreeNode(-10);
        obj.root.right = new TreeNode(19);
        
        obj.root.left.left = new TreeNode(-20);
        obj.root.left.right = new TreeNode(0);
        obj.root.right.left = new TreeNode(17);
        
        System.out.println(obj.isBSTIterative(obj.root));
    }
    
    public boolean isBSTIterative(TreeNode root) {
        if (root == null) {
            return true;
        }

        Deque<TreeNode> stack = new LinkedList<>();
        TreeNode node = root;
        int prev = Integer.MIN_VALUE;
        int current;
        while ( true ) {
            if (node != null) {
                stack.addFirst(node);
                node = node.left;
            } else {
                if (stack.isEmpty()) {
                    break;
                }
                node = stack.pollFirst();
                current = node.val;
                if (current < prev) {
                    return false;
                }
                prev = current;
                node = node.right;
            }
        }
        return true;
    }
}
