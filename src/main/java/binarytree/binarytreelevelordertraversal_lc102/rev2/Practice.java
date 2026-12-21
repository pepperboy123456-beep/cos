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
package binarytree.binarytreelevelordertraversal_lc102.rev2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    
    TreeNode root;
    
    public static void main(String[] args) {
        
        Practice obj = new Practice();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        obj.root.right.left = new TreeNode(6);
        obj.root.right.right = new TreeNode(7);
        
        List<List<Integer>> output = obj.levelOrder(obj.root);
        for(int i = 0;i<output.size();i++)
            System.out.println(output.get(i) + " ");
    }
    
    public List<List<Integer>> levelOrder(TreeNode root) {
        
        List<List<Integer>> output = new ArrayList<>();
        
        if(root == null)
            return output;
        
        Queue<TreeNode> parentQueue = new LinkedList<>();
        parentQueue.add(root);
        
        while(parentQueue.size() > 0)
        {
            int parentCount = parentQueue.size();
            
            List<Integer> outputHere = new ArrayList<>();
            for(int i = 0;i<parentCount;i++)
            {
                TreeNode parent = parentQueue.poll();
                outputHere.add(parent.val);
                
                if(parent.left != null)
                    parentQueue.add(parent.left);
                
                if(parent.right != null)
                    parentQueue.add(parent.right);
            }
            
            output.add(outputHere);
        }
        
        return  output;
    }
}
