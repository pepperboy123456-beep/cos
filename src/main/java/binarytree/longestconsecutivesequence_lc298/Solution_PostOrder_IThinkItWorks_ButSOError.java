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
public class Solution_PostOrder_IThinkItWorks_ButSOError
{
    TreeNode root;
    
    public static void main(String[] args) {
        Solution_PostOrder_IThinkItWorks_ButSOError obj = new Solution_PostOrder_IThinkItWorks_ButSOError();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(4);
        
        obj.root.left.left = new TreeNode(3);
        
        obj.root.right.left = new TreeNode(5);
        obj.root.right.right = new TreeNode(6);
        
        obj.root.right.right.left = new TreeNode(7);
                
        System.out.println(obj.longestConsecutive(obj.root));
    }
    
    public int longestConsecutive(TreeNode root)
    {
        Metadata rootMetadata = longestConsecutiveHelper(root);
        return rootMetadata.maxCount;
    }
    public Metadata longestConsecutiveHelper(TreeNode root)
    {
        if(root == null)
            return new Metadata(null, 0, 0);
        
        Metadata left = longestConsecutiveHelper(root.left);
        Metadata right = longestConsecutiveHelper(root.right);
        
        int leftRunningCount = 1;//1 is imp. bec., if not consecutive, you want to restart, same as l64 on pre implementation
        if( (left.prev != null) && (left.prev-1 == root.val) )
            leftRunningCount = left.runningCount + 1;
        
        int rightRunningCount = 1;//1 is imp. bec., if not consecutive, you want to restart, same as l64 on pre implementation
        if( (right.prev != null) && (right.prev-1 == root.val) )
            rightRunningCount = right.runningCount + 1;
        
        int maxCount = Math.max(Math.max(leftRunningCount, rightRunningCount), Math.max(left.maxCount, right.maxCount));
        return new Metadata(root.val, maxCount, Math.max(leftRunningCount, rightRunningCount));
    }
    
    class Metadata
    {
        Integer prev;
        int maxCount;
        int runningCount;
             
        public Metadata(Integer prev, int maxCount, int runningCount) {
            this.prev = prev;
            this.maxCount = maxCount;
            this.runningCount = runningCount;
        }
    }
}
