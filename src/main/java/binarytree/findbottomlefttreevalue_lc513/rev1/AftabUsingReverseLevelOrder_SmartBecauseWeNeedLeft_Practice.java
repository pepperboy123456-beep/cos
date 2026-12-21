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
public class AftabUsingReverseLevelOrder_SmartBecauseWeNeedLeft_Practice {
    
    TreeNode root;
    
    public static void main(String[] args) {
        AftabUsingReverseLevelOrder_SmartBecauseWeNeedLeft_Practice obj = new AftabUsingReverseLevelOrder_SmartBecauseWeNeedLeft_Practice();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        obj.root.right.left = new TreeNode(6);
        obj.root.right.right = new TreeNode(7);
        
        System.out.println(obj.findBottomLeftValue(obj.root));
    }
    
    public int findBottomLeftValue(TreeNode root) {
        
        Queue<TreeNode> parentQueue = new LinkedList<>();
        parentQueue.add(root);
        TreeNode leftMostNode = null;
        
        while(parentQueue.size() > 0)
        {
            TreeNode parent = parentQueue.poll();
            leftMostNode = parent;
            
            if(parent.right != null)
                parentQueue.add(parent.right);
            
            if(parent.left != null)
                parentQueue.add(parent.left);            
        }
        
        return leftMostNode.val;
    }
}
