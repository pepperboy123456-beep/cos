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
package binarytree.lowestcommonancestorofabinarytree_lc236;

import binarytree.binarytreerevisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        TreeNode root = new TreeNode(1);
        
        root.left = new TreeNode(2);
        root.right = new TreeNode(5);
        
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);
        
        System.out.println(obj.lowestCommonAncestor(root, root.left, root.right));
    }
    
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || p == null || q == null)
            return null;
        return lowestCommonAncestorHelper(root, p, q);
    }    
    public TreeNode lowestCommonAncestorHelper(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null)
            return null;
        
        if(root == p)
            return p;
        
        if(root == q)
            return q;
        
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if(left!=null && right!=null)
            return root;
        if(left != null)
            return left;
        return right;
    }
}
