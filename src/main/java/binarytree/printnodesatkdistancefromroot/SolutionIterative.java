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
package binarytree.printnodesatkdistancefromroot;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

import binarytree.binarytreerevisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class SolutionIterative {
    public static void main(String[] args) {
        SolutionIterative obj = new SolutionIterative();
        
        TreeNode root = new TreeNode(1);
        
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        
        root.right.left = new TreeNode(6);        
        root.right.right = new TreeNode(7);
        
        root.right.right.left = new TreeNode(8);
        
        root.right.right.left.left = new TreeNode(9);
        root.right.right.left.right = new TreeNode(10);
        
        System.out.println(obj.printNodesAtKDistanceFromRoot(root, 3));
    }
    
    public ArrayList<Integer> printNodesAtKDistanceFromRoot(TreeNode root, int k)
    {
        if(root == null)
            return null;
        
        Queue<TreeNode> toDo = new LinkedList<>();
        toDo.add(root);
        for(int i = 0;i<k;i++)
        {
            int parents = toDo.size();
            for(int j = 0;j<parents;j++)
            {
                TreeNode parent = toDo.poll();
                if(parent.left != null)
                    toDo.add(parent.left);
                if(parent.right != null)
                    toDo.add(parent.right);
            }
        }
        
        ArrayList<Integer> output = new ArrayList<Integer>();
        while(toDo.size() > 0)
            output.add(toDo.poll().val);
        return output;
    }
}
