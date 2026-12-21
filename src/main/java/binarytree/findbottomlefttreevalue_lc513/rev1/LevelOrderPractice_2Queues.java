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
package binarytree.findbottomlefttreevalue_lc513.rev1;

import java.util.LinkedList;
import java.util.Queue;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class LevelOrderPractice_2Queues {
    
    TreeNode root;
    
    public static void main(String[] args) {
        LevelOrderPractice_2Queues obj = new LevelOrderPractice_2Queues();
        
//        obj.root = new TreeNode(1);
//        
//        obj.root.left = new TreeNode(2);
//        obj.root.right = new TreeNode(3);
//        
//        obj.root.left.left = new TreeNode(4);
//        obj.root.left.right = new TreeNode(5);
//        obj.root.right.left = new TreeNode(6);
//        obj.root.right.right = new TreeNode(7);
        
        obj.root = new TreeNode(88);
        
        obj.root.left = new TreeNode(-44);
        obj.root.left.right = new TreeNode(56);
        
        System.out.println(obj.findBottomLeftValue(obj.root));
    }
    
    public int findBottomLeftValue(TreeNode root)
    {
        Queue<TreeNode> parent = new LinkedList<>();
        TreeNode leftMostNode = root;
        
        parent.add(root);
        
        while(parent.size() > 0)
        {
            Queue<TreeNode> children = new LinkedList<>();
            
            while(parent.size() > 0)
            {
                TreeNode current = parent.poll();
                if(current.left != null)
                    children.add(current.left);
                if(current.right != null)
                    children.add(current.right);
            }
            
            parent = children;
            if(children.size() != 0)
                leftMostNode = children.peek();
        }
        
        return leftMostNode.val;
    }
}
