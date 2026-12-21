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
package binarytree.sumofleftleaves_lc404.rev1;

import java.util.LinkedList;
import java.util.Queue;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class AftabIterative {
    
    TreeNode root;
    
    public static void main(String[] args) {
        AftabIterative obj = new AftabIterative();
        
        obj.root = new TreeNode(3);
        obj.root.left = new TreeNode(9);
        obj.root.right = new TreeNode(20);
        obj.root.right.left = new TreeNode(15);
        obj.root.right.right = new TreeNode(7);
        
        System.out.println(obj.sumOfLeftLeaves(obj.root));
    }
    
    public int sumOfLeftLeaves(TreeNode root) {
        
        if(root == null)
            return 0;
        
        int ret = 0;
        Queue<TreeNode> toDo = new LinkedList<>();
        toDo.add(root);
        
        while(toDo.size() > 0)
        {
            TreeNode current = toDo.poll();
            
            if(current.left != null)
            {
                if(current.left.left== null && current.left.right == null)
                    ret += current.left.val;
                else
                    toDo.add(current.left);
            }
            
            if(current.right !=null)
                toDo.add(current.right);
        }
        
        return ret;
    }
    
}
