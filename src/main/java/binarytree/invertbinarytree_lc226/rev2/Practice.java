/*
 * FlipATree.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.invertbinarytree_lc226.rev2;

import binarytree.revisit.Tree;
import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    
    Tree tree;
    
    public Practice() {
        tree = new Tree();
        
        int[] a = {50, 25, 100, 12, 37, 75, 150};
        for(int i = 0;i<a.length;i++)
            tree.insert(a[i]);
    }
    
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        obj.tree.inorder(obj.tree.root);
        System.out.println("");
        
        obj.invertTree(obj.tree.root);
        
        obj.tree.inorder(obj.tree.root);
        System.out.println("");
    }
    
    public TreeNode invertTree(TreeNode root)
    {
        if(root == null)
            return null;
        
        TreeNode temp = null;
        temp = root.left;
        root.left = root.right;
        root.right = temp;
        
        invertTree(root.left);
        invertTree(root.right);
        
        return root;
    }
}
