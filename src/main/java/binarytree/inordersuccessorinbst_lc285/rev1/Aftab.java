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
public class Aftab {
    public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
        ReturnStatus status = inorderSuccessorHelper(root, p);
        
        if(status.node == root && root.val <= p.val)
            return null;
        return status.node;
    }
    
    public ReturnStatus inorderSuccessorHelper(TreeNode root, TreeNode p) {
        ReturnStatus status = null;
        if(root == p)
        {
            if(p.right != null)
            {
                p = p.right;
                while(p.left!=null)
                {
                    p = p.left;
                }
                return new ReturnStatus( p, true);
            }
            else
            {
                return new ReturnStatus(root, false);
            }
        }
        
        else if(p.val < root.val)
        {
            status = inorderSuccessorHelper(root.left, p);
        }
        
        else
        {
            status = inorderSuccessorHelper(root.right, p);
        }
        
        if(status.found == false)
        {
            if(root.left == status.node)
                return new ReturnStatus(root, true);
            else
                return new ReturnStatus(root, false);
        }
        else
            return status;
    }
}

class ReturnStatus
{
    TreeNode node;
    boolean found;
    
    public ReturnStatus( TreeNode node, boolean found)
    {
        this.node = node;
        this.found = found;
    }
}