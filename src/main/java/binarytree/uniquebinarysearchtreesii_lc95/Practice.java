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
package binarytree.uniquebinarysearchtreesii_lc95;

import java.util.ArrayList;
import java.util.List;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        
        Practice obj = new Practice();
        
        System.out.println(obj.generateTrees(3));
    }

    public List<TreeNode> generateTrees(int n) {
        
        if(n == 0)
            return new ArrayList<>();
        
        List<TreeNode> trees = generateTreesHelper(1, n);
        return trees;
    }
    
    public List<TreeNode> generateTreesHelper(int s, int e) {
        if(s > e)
        {
            List<TreeNode> output = new ArrayList<>();
            output.add(null);
            return output;
        }
        
        List<TreeNode> output = new ArrayList<>();
        for(int i = s;i<=e;i++)
        {
            List<TreeNode> left = generateTreesHelper(s, i-1);
            List<TreeNode> right = generateTreesHelper(i+1, e);
            
            for(TreeNode l : left)
            {
                for(TreeNode r : right)
                {
                    TreeNode root = new TreeNode(i);
                    root.left = l;
                    root.right = r;
                    output.add(root);
                }
            }
        }
        return output;
    }
}
