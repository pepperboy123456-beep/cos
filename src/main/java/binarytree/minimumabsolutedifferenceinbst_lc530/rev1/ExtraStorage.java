/*
 * ExtraStorage.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.minimumabsolutedifferenceinbst_lc530.rev1;

import java.util.ArrayList;

import binarytree.revisit.Tree;
import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class ExtraStorage {
    public static void main(String[] args) {
        ExtraStorage obj = new ExtraStorage();
        
        obj.test();
    }
    
    public void test()
    {
        Tree tree = new Tree();
        
        tree.insert(1);
        tree.insert(3);
        tree.insert(2);
        
        System.out.println(getMinimumDifference(tree.root));
    }
    
    public int getMinimumDifference(TreeNode root) {
        ArrayList<Integer> elements = new ArrayList<>();
        
        inorder(root, elements);
        
        int diff = Integer.MAX_VALUE;
        for(int i = 1;i<elements.size();i++)
        {
            diff = Math.min(diff, elements.get(i)-elements.get(i-1));
        }
        
        return diff;
    }
    
    public void inorder(TreeNode root, ArrayList<Integer> elements)
    {
        if(root == null)
            return;
            
        inorder(root.left, elements);
        elements.add(root.val);
        inorder(root.right, elements);
    }
}
