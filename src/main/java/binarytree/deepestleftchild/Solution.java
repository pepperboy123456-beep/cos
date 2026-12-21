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
package binarytree.deepestleftchild;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    TreeNode root;
    
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        obj.root = new TreeNode(88);
        
        obj.root.left = new TreeNode(-44);
        obj.root.left.right = new TreeNode(56);
        
        obj.root.left.right.left = new TreeNode(40);
        obj.root.left.right.left.left = new TreeNode(20);
        
        System.out.println(obj.deepestLeftChild(obj.root));
    }
    
    public int deepestLeftChild(TreeNode root)
    {
        if(root == null)
            return -1;
             
        int[] maxLevel = new int[1];
        maxLevel[0] = -1;
        TreeNode[] output = new TreeNode[1];
        output[0] = null;
        deepestLeftChild(root, 0, maxLevel, output);
        if(output[0] != null)
            return output[0].val;
        return -1;
    }
    public void deepestLeftChild(TreeNode root, int level, int[] maxLevel, TreeNode[] output)
    {
        if(root == null)
            return;
        
        if(root.left != null && root.left.left == null && level>maxLevel[0])
        {
            maxLevel[0] = level;
            output[0] = root.left;
        }
        
        deepestLeftChild(root.left, level+1, maxLevel, output);
        deepestLeftChild(root.right, level+1, maxLevel, output);         
    }       
}
