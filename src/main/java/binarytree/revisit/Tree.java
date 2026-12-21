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
package binarytree.revisit;

/**
 * @author aftabhassan
 *
 */
public class Tree {
    public TreeNode root;
    
    public Tree() {
        root = null;
    }
    
    // insert
    public void insert( int val )
    {
        TreeNode node = new TreeNode(val);
        
        if(root == null)
            root = node;
        else
        {
            TreeNode trav = root;
            
            while( (trav.left != null && val<=trav.val) || (trav.right != null && val > trav.val))
            {
                if(val <= trav.val)
                    trav = trav.left;
                else
                    trav = trav.right;
            }
            
            if(val <= trav.val)
                trav.setLeft(node);
            else
                trav.setRight(node);
        }
    }
    
    public void insertIntoBSTWithoutPreTrav(int newVal)
    {
        TreeNode newNode = new TreeNode(newVal);
        
        if(root == null)
        {
            root = newNode;
            return;
        }
        
        TreeNode trav = root;
        while(trav.left!= null && newVal<=trav.val || trav.right!=null && newVal>= trav.val)
        {
            if(newVal < trav.val)
                trav = trav.left;
            else
                trav = trav.right;
        }
        
        if(newVal >= trav.val)
            trav.setRight(newNode);
        else
            trav.setLeft(newNode);
    }
    
    //http://stackoverflow.com/questions/14825492/recursive-binary-search-tree-insert
    public TreeNode insertRecursive(TreeNode root, int val)
    {
        if( root == null)
            return new TreeNode(val);
        
        if(val <= root.val)
            root.left = insertRecursive(root.left, val);
        else
            root.right = insertRecursive(root.right, val);
        
        return root;
    }
    
    public void insertIntoBSTWithPreTrav(int newVal)
    {
        TreeNode newNode = new TreeNode(newVal);
        
        if(root == null)
        {
            root = newNode;
            return;
        }
        
        TreeNode trav = root;
        TreeNode preTrav = null;
        while(trav != null)
        {
            preTrav = trav;
            
            if(newVal >= trav.val)
                trav = trav.right;
            else
                trav = trav.left;
        }
        
        if(newVal >= preTrav.val)
            preTrav.setRight(newNode);
        else
            preTrav.setLeft(newNode);
    }
    
    // search
    public TreeNode findNode(TreeNode node, int val)
    {
        if(node == null)
            return null;
        
        else if( node.val == val )
            return node;
        
        else if(val < node.val )
            return findNode(node.left, val);
        
        else
            return findNode(node.right, val);
        
    }
    
    // Traversals
    // inorder L N R
    public void inorder(TreeNode node)
    {
        if(node == null)
            return;
        
        inorder(node.getLeft());
        System.out.print(node.getVal() + " ");
        inorder(node.getRight());
    }
    // post order L R N
    public void postorder(TreeNode node)
    {
        if(node == null)
            return;
        
        postorder(node.getLeft());
        postorder(node.getRight());
        System.out.print(node.getVal() + " ");
    }
    // pre order N L R
    public void preOrder( TreeNode node )
    {
        if( node == null)
            return;
        
        System.out.println(node.getVal());
        preOrder(node.getLeft());
        preOrder(node.getRight());
    }
    
    
    // Getters Setters
    /**
     * @return the root
     */
    public TreeNode getRoot() {
        return root;
    }

    /**
     * @param root the root to set
     */
    public void setRoot(TreeNode root) {
        this.root = root;
    }
    
}
