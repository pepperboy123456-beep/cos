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
package binarytree.longestconsecutivesequence_lc298;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Practice_DOESNOTWORK_IKNOWWHY
{
    TreeNode root;
    
    public static void main(String[] args) {
        Practice_DOESNOTWORK_IKNOWWHY obj = new Practice_DOESNOTWORK_IKNOWWHY();
        
        obj.root = new TreeNode(1);
        
        obj.root.right = new TreeNode(3);
        
        obj.root.right.left = new TreeNode(2);
        obj.root.right.right = new TreeNode(4);
        
        obj.root.right.right.right = new TreeNode(5);
        
//        obj.root = new TreeNode(1);
//        
//        obj.root.left = new TreeNode(3);
//        obj.root.right = new TreeNode(3);
//        
//        obj.root.left.left = new TreeNode(3);
//        obj.root.right.right = new TreeNode(4);
//        
//        obj.root.right.right.right = new TreeNode(5);
        
        System.out.println(obj.longestConsecutive(obj.root));
    }
    
    public int longestConsecutive(TreeNode root)
    {
       if(root == null)
           return 0;
       
       int[] max = new int[1];
       int[] currentCount = new int[1];
       currentCount[0] = 1;
       TreeNode[] prev = new TreeNode[1];
       longestConsecutive(root, prev, max, currentCount);
       
       return max[0];
    }
    public void longestConsecutive(TreeNode root, TreeNode[] prev, int[] max, int[] currentCount)
    {
        if(root == null)
            return;
        
        prev[0] = root;
        longestConsecutive(root.left, prev, max, currentCount);
        
        if(prev[0].val == root.val)
        {
            currentCount[0]++;
            max[0] = Math.max(max[0], currentCount[0]);
        }
        else
            currentCount[0] = 1;

        longestConsecutive(root.right, prev, max, currentCount);
    }
    /*
     * public int longestConsecutive(TreeNode root)
    {
        int[] max = new int[1];
        longestConsecutiveHelper(root, null, 0, max);
        return max[0];
    }
    
    public void longestConsecutiveHelper(TreeNode root, TreeNode prev, int count, int[] max)
    {
        if(root == null)
            return;
        
        if(prev == null || prev.val == root.val-1)
            count++;
        else
            count = 1;
        max[0] = Math.max(max[0], count);
            
        longestConsecutiveHelper(root.left, root, count, max);
        longestConsecutiveHelper(root.right, root, count, max);
    }
     */
}
