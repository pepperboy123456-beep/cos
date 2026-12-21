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
package binarytree.sumofkelementsinabst.rev1;

/**
 * @author aftabhassan
 *
 */
public class Tree {
    public TreeNode root;
    
    public Tree() {
        root = null;
    }
    
    public void insert(int val)
    {
        root = insert(root, val);
    }
    
    public TreeNode insert(TreeNode root, int val)
    {
        if(root == null)
            return new TreeNode(val);
        
        if(val <= root.val)
        {
            root.countOfThisElementPlusLeftSubTree++;
            root.left = insert(root.left, val);
//            root.sumOfThisElementPlusLeftSubTree = root.val + root.left.sumOfThisElementPlusLeftSubTree; // this will not work because you are not considering the elements on the right
            root.sumOfThisElementPlusLeftSubTree += val;
        }
        else
            root.right = insert(root.right, val);
            
       return root;     
    }
    
}
