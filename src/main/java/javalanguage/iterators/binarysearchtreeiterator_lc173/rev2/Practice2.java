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
package javalanguage.iterators.binarysearchtreeiterator_lc173.rev2;

import java.util.Stack;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Practice2 {
    
    Stack<TreeNode> stack;
    
    public Practice2(TreeNode root) {
        stack = new Stack<>();
        pushLeftSubTree(root);
    }

    /** @return whether we have a next smallest number */
    public boolean hasNext() {
        return stack.size()!=0;
    }

    /** @return the next smallest number */
    public int next() {
        TreeNode current = stack.pop();
        
        if(current.right != null)
            pushLeftSubTree(current.right);
        
        return current.val;
    }
    
    public void pushLeftSubTree(TreeNode root)
    {
        if(root == null)
            return;
        
        stack.push(root);
        pushLeftSubTree(root.left);
    }
}
