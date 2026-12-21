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
package binarytree.binarytreepaths_lc257.rev1;

import java.util.ArrayList;
import java.util.List;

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
    
    public List<String> binaryTreePaths(TreeNode root) {
        
        if(root == null)
        {
            List<String> output = new ArrayList<String>();
            return output;
        }
        
        if((root.left == null) && (root.right == null))
        {
            List<String> output = new ArrayList<String>();
            output.add(String.valueOf(root.val));
            return output;
        }
        
        List<String> ret = new ArrayList<String>();
        List<String> recLeft = binaryTreePaths(root.left);
        List<String> recRight = binaryTreePaths(root.right);
        
        for(int i = 0;i<recLeft.size();i++)
        {
            String s = recLeft.get(i);
            s = root.val + "->" + s;
            ret.add(s);
            
        }
        
        for(int i = 0;i<recRight.size();i++)
        {
            String s = recRight.get(i);
            s = root.val + "->" + s;
            ret.add(s);
        }
        
        return ret;
    }
    
}

class TreeNode {
    
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) { val = x; }
}
