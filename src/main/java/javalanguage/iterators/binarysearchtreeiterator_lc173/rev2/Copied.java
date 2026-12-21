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
public class Copied {
    
    private Stack<TreeNode> stack = new Stack<TreeNode>();
    
    public Copied(TreeNode root) {
        pushAll(root);
    }
    
    /** @return whether we have a next smallest number */
    public boolean hasNext() {
        return !stack.isEmpty();
    }

    /** @return the next smallest number */
    public int next() {
        TreeNode tmpNode = stack.pop();
        pushAll(tmpNode.right);
        return tmpNode.val;
    }
    
    private void pushAll(TreeNode node) {
        while(node != null)
        {
            stack.push(node);
            node = node.left;
        }
    }
}