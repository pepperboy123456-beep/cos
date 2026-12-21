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
package binarytree.inordersuccessorinbst_lc285.rev1;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 * 
 */
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Solution {
    public TreeNode successor(TreeNode root, TreeNode p) {
        if (root == null)
          return null;

        //The trick here is to recurse even if we have found the node (root.val == p.val),
        //and convert every case to the difficult case, where the node does not have a right sub tree,
        //and you have to go higher up in the tree to find the place from where it went left,
        //basically, the point at which, root.val > p.val
        if (root.val <= p.val)
        {
            return successor(root.right, p);
        } 
        else 
        {
            TreeNode left = successor(root.left, p);
            return (left != null) ? left : root;
        }
      }   
}