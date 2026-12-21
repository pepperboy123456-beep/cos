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
import java.util.List;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class ZigZagHitachi {
    
    TreeNode root;
    
    public static void main(String[] args) {
        
        ZigZagHitachi obj = new ZigZagHitachi();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        obj.root.right.left = new TreeNode(6);
        obj.root.right.right = new TreeNode(7);
        
        obj.root.left.left.left = new TreeNode(8);
        obj.root.left.left.right = new TreeNode(9);
        obj.root.left.right.left = new TreeNode(10);
        obj.root.left.right.right = new TreeNode(11);
        obj.root.right.left.left = new TreeNode(12);
        obj.root.right.left.right = new TreeNode(13);
        obj.root.right.right.left = new TreeNode(14);
        obj.root.right.right.right = new TreeNode(15);
        
        List<List<Integer>> output = obj.levelOrder(obj.root);
        for(int i = 0;i<output.size();i++)
            System.out.println(output.get(i) + " ");
    }
    
    public List<List<Integer>> levelOrder(TreeNode root) {
        
        List<List<Integer>> output = new ArrayList<>();
        
        if(root == null)
            return output;
        
        List<TreeNode> parentQueue = new ArrayList<>();
        parentQueue.add(root);
        
        boolean evenRound = true;
        while(parentQueue.size() > 0)
        { 
            int count = parentQueue.size();
            
            List<Integer> outputHere = new ArrayList<>();
            for(int i = count-1;i>=0;i--)
            {
                TreeNode current = parentQueue.remove(i);
                outputHere.add(current.val);
                
                if(evenRound)
                {
                    if(current.left != null)
                        parentQueue.add(current.left);
                    if(current.right != null)
                        parentQueue.add(current.right);    
                }
                else
                {
                    if(current.right != null)
                        parentQueue.add(current.right);
                    if(current.left != null)
                        parentQueue.add(current.left);
                }                
            }
            
            output.add(outputHere);
            evenRound = !evenRound;
        }
        
        return  output;
    }
}
