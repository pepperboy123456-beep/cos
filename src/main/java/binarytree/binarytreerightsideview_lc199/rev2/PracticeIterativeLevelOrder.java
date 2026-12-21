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
package binarytree.binarytreerightsideview_lc199.rev2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class PracticeIterativeLevelOrder {
    
    TreeNode root;
    
    public static void main(String[] args) {
        PracticeIterativeLevelOrder obj = new PracticeIterativeLevelOrder();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        obj.root.right.left = new TreeNode(6);
        obj.root.right.right = new TreeNode(7);
        
        System.out.println(obj.rightSideView(obj.root));
    }
    
    public List<Integer> rightSideView(TreeNode root) {                
        List<Integer> output = new ArrayList<>();
        if(root == null)
            return output;
        
        Queue<TreeNode> toDo = new LinkedList<>();
        toDo.add(root);
        while(toDo.size() > 0)
        {
            int parentCount = toDo.size();
            for(int i = 0;i<parentCount;i++)
            {
                TreeNode parent = toDo.poll();
                
                if(i == parentCount-1)
                    output.add(parent.val);
                
                if(parent.left != null)
                    toDo.add(parent.left);
                if(parent.right != null)
                    toDo.add(parent.right);
            }
        }
        
        return output;
    }
}
