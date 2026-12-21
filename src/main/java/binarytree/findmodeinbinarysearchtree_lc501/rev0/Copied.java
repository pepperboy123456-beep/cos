/*
 * Copied2.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.findmodeinbinarysearchtree_lc501.rev0;

import java.util.ArrayList;
import java.util.List;

import binarytree.revisit.Tree;
import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    Integer prev = null;
    int count = 1;
    int max = 0;
    Tree tree;
    public int[] findMode(TreeNode root) {
        if (root == null) return new int[0];
        
        List<Integer> list = new ArrayList<>();
        traverse(root, list);
        
        int[] res = new int[list.size()];
        for (int i = 0; i < list.size(); ++i) res[i] = list.get(i);
        return res;
    }
    
    private void traverse(TreeNode root, List<Integer> list) 
    {
        if (root == null) return;
        traverse(root.left, list);
        if (prev != null)
        {
            if (root.val == prev)
                count++;
            else
                count = 1;
        }
        if (count > max)
        {
            max = count;
            list.clear();
            list.add(root.val);
        }
        else if (count == max) 
        {
            list.add(root.val);
        }
        prev = root.val;
        traverse(root.right, list);
    }
    
    public static void main(String[] args) {
        Copied obj = new Copied();
        
        obj.tree = new Tree();
        
        int[] a = {100, 50, 150, 50, 50, 150, 200};
        for(int i = 0;i<a.length;i++)
            obj.tree.insert(a[i]);
        obj.print(obj.findMode(obj.tree.root));
        
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
 
}
