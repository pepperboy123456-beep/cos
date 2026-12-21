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
package binarytree.findlargestvalueineachtreerow_lc515.rev1;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    
    TreeNode root;
    
    public static void main(String[] args) {
        
        Copied obj = new Copied();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        obj.root.right.left = new TreeNode(6);
        obj.root.right.right = new TreeNode(7);
        
        List<Integer> output = obj.largestValues(obj.root);
        for(int i = 0;i<output.size();i++)
            System.out.println(output.get(i) + " ");
    }
    
    public List<Integer> largestValues(TreeNode root) {
        List<Integer> output = new LinkedList<Integer>();
        
        if(root == null)
            return output;
        
        Queue<TreeNode> toDo = new LinkedList<>();
        toDo.add(root);

        while(toDo.size() > 0)
        {
            int numberOfNodesInParentLevel = toDo.size();
            int max = Integer.MIN_VALUE;
            
            for(int i = 0;i<numberOfNodesInParentLevel;i++)
            {
                TreeNode current = toDo.poll();
                max = Math.max(max, current.val);
                
                if(current.left != null)
                    toDo.add(current.left);
                
                if(current.right != null)
                    toDo.add(current.right);
            }
            
            output.add(max);
        }
        
        return output;
    }
}
