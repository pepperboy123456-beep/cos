/*
 * Tree.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.binarytreerevisit;

/**
 * @author aftabhassan
 *
 */
public class Tree {
    TreeNode root;
    
    public Tree()
    {
        this.root = null;
    }
    
    public void inorder(TreeNode node)
    {
        if(node == null)
            return;
        
        System.out.println( node.val );
        inorder( node.left );
        inorder( node.right );
    }
}
