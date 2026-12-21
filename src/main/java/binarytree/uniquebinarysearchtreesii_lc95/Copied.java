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
package binarytree.uniquebinarysearchtreesii_lc95;

import java.util.LinkedList;
import java.util.List;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    public static void main(String[] args) {
        
        Copied obj = new Copied();
        
        System.out.println(obj.generateTrees(3));
    }
    
    public List<TreeNode> generateTrees(int n) {
        if(n == 0)
            return null;
        
        return generateSubtrees(0, n-1);
    }

    private List<TreeNode> generateSubtrees(int s, int e)
    {
        List<TreeNode> res = new LinkedList<TreeNode>();
        if (s > e)
        {
            res.add(null); // empty tree
            return res;
        }

        for (int i = s; i <= e; ++i)
        {
            List<TreeNode> leftSubtrees = generateSubtrees(s, i - 1);
            List<TreeNode> rightSubtrees = generateSubtrees(i + 1, e);

            for (TreeNode left : leftSubtrees)
            {
                for (TreeNode right : rightSubtrees)
                {
                    TreeNode root = new TreeNode(i+1);
                    root.left = left;
                    root.right = right;
                    res.add(root);
                }
            }
        }
        return res;
    }
}
