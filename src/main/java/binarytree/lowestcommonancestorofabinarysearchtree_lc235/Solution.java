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
package binarytree.lowestcommonancestorofabinarysearchtree_lc235;

import binarytree.binarytreerevisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        TreeNode root = new TreeNode(5);
        
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        
        root.left.left.left = new TreeNode(1);
        
        System.out.println(obj.lowestCommonAncestor(root, root.left.left, root.left.right));
    }
    
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || p == null || q == null)
            return null;
        return lowestCommonAncestorHelper(root, p, q);
    }    
    public TreeNode lowestCommonAncestorHelper(TreeNode root, TreeNode p, TreeNode q) {        
        if( (root.val >= p.val && root.val <= q.val) || (root.val >= q.val && root.val <= p.val) )
            return root;
        
        if(root.val <= p.val && root.val <= q.val)
            return lowestCommonAncestorHelper(root.right, p, q);
        
        return lowestCommonAncestorHelper(root.left, p, q);
    }
}
