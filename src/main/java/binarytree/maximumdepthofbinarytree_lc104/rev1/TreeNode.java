/*
 * TreeNode.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.maximumdepthofbinarytree_lc104.rev1;

/**
 * @author aftabhassan
 *
 */
public class TreeNode 
{
    int val;
    TreeNode left;
    TreeNode right;
    
    public TreeNode(int x)
    { 
        this.val = x;
    }
    
    @Override
    public String toString()
    {
        return this.val + " ";
    }
}
