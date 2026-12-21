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
package binarytree.binarytreeinordertraversal_lc94.rev1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class AftabWithVisited {
    
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<Integer>();
        
        Set<TreeNode> visited = new HashSet<>();
        Stack<TreeNode> stack = new Stack<>();
        
        if(root != null)
            stack.push(root);
        
        while(stack.size() > 0)
        {
            TreeNode top = stack.peek();
            if(top.left != null && !list.contains(top.left.val))
            {
                stack.push(top.left);
                visited.add(top.left);
            }
                
            else
            {
                list.add(stack.pop().val);
                
                if(top.right != null && !visited.contains(top.right.val))
                {
                    stack.push(top.right);
                    visited.add(top.right);
                }
                
            }        
        }

        return list;
    }
}
