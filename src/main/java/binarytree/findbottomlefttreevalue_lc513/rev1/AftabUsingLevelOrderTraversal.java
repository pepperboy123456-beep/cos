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
public class AftabUsingLevelOrderTraversal {
    
    TreeNode root;
    
    public static void main(String[] args) {
        AftabUsingLevelOrderTraversal obj = new AftabUsingLevelOrderTraversal();
        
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
        
        Queue<TreeNode> toDo = new LinkedList<>();
        toDo.add(root);
        int leftMost = -1;
        
        while(toDo.size() > 0)
        {
            int numberOfNodesInCurrentLevel = toDo.size();
            
            for(int i = 0;i<numberOfNodesInCurrentLevel;i++)
            { 
                TreeNode current = toDo.poll();
                
                if(i == 0)
                    leftMost = current.val;
                
                if(current.left!=null)
                    toDo.add(current.left);
                if(current.right!= null)
                    toDo.add(current.right);
            }
        }
        
        return leftMost;
    }
}
