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
package binarytree.findmodeinbinarysearchtree_lc501.rev0;

import java.util.ArrayList;

import binarytree.revisit.Tree;
import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class FindModeInBST {
    
    Tree tree;
    
    public static void main(String[] args) {
        FindModeInBST obj = new FindModeInBST();
        
        obj.tree = new Tree();
        
        obj.tree.root = new TreeNode(100);
        obj.tree.root.left = new TreeNode(50);
        obj.tree.root.left.left = new TreeNode(50);
        obj.tree.root.left.left.left = new TreeNode(30);
        obj.tree.root.left.left.right = new TreeNode(50);
        obj.tree.root.left.left.left.left = new TreeNode(30);
        obj.tree.root.left.left.left.left.left = new TreeNode(30);
        obj.tree.root.left.right = new TreeNode(50);
        obj.tree.root.right = new TreeNode(150);
        obj.tree.root.right.left = new TreeNode(150);
        obj.tree.root.right.right = new TreeNode(200);
        obj.print(obj.findMode(obj.tree.root));
        
    }
    
    public int[] findMode(TreeNode root) {
        
        int[] maxCount = new int[1];
        int[] currCount = new int[1];
        TreeNode[] prev = new TreeNode[1];
        ArrayList<Integer> output = new ArrayList<>(); 
        findModeHelper(root, maxCount, currCount, prev, output);
        
        int[] outputInArrayForm = new int[output.size()];
        for(int i = 0;i<output.size();i++)
            outputInArrayForm[i] = output.get(i);
        
        return outputInArrayForm;
    }
    public void findModeHelper(TreeNode root, int[] maxCount, int[] currCount, TreeNode[] prev, ArrayList<Integer> output)
    {
        if(root == null)
            return;
        
        findModeHelper(root.left, maxCount, currCount, prev, output);
        
        if( (prev[0] == null) || (root.val == prev[0].val) )
        {
            currCount[0]++;
        }
        else
        {
            currCount[0] = 1;
        }
        
        if(currCount[0] == maxCount[0])
        {
            output.add(root.val);
        }
        
        else if(currCount[0] > maxCount[0])
        {
            maxCount[0] = currCount[0];
            output.clear();
            output.add(root.val);
        }
        
        prev[0] = root;
        
        findModeHelper(root.right, maxCount, currCount, prev, output);
    }

    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
    }
}