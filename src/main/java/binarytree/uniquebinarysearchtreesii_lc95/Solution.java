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
public class Solution {
    public static void main(String[] args) {
        
        Solution obj = new Solution();
        
        System.out.println(obj.generateTrees(3));
    }
    
    public List<TreeNode> generateTrees(int n) {
        
        if(n == 0)
            return new ArrayList<TreeNode>();
        
        return generateTrees(1, n);
    }
    
    public List<TreeNode> generateTrees(int s, int e) {
        
        if(s > e)
        {
            List<TreeNode> ret = new ArrayList<>();
            ret.add(null);//this is important, this is valid
            return ret;
        }
            
        List<TreeNode> ret = new ArrayList<>();
        
        for(int i = s;i<=e;i++)
        {
            List<TreeNode> left = generateTrees(s, i-1);//all numbers less than i come to the left
            List<TreeNode> right = generateTrees(i+1, e);//all numbers greater than i come to the right
            
            for(TreeNode l : left)
            {
                for(TreeNode r : right)
                {                    
                    TreeNode root = new TreeNode(i);
                    root.left = l;
                    root.right = r;
                    ret.add(root);
                }
            }
        }
        
        return ret;
    }
}
