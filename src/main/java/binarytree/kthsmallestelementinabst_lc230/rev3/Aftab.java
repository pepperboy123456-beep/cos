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
package binarytree.kthsmallestelementinabst_lc230.rev3;

/**
 * @author aftabhassan
 *
 */
public class Aftab {

    Tree tree = new Tree();
    
    /**
     * 
     */
    public Aftab() {
 
    }
    
    public static void main( String[] args ) {
        Aftab obj = new Aftab();
        
        obj.insert();
        for(int i = 1;i<13;i++)
            System.out.println( obj.kthSmallest( obj.tree.root, 13 ) );
    }
    
    public int kthSmallest(TreeNode root, int k) {
        
        int countRootPlusLeft = count( root );
        if(countRootPlusLeft == k)
            return root.val;
        else if(countRootPlusLeft < k)
            return kthSmallest( root.right, k - countRootPlusLeft );
        else
            return kthSmallest( root.left, k );
    }
    
    public int count(TreeNode root)
    {
        return 1 + countLeft( root.left );
    }
    
    public int countLeft(TreeNode root)
    {
        if(root == null)
            return 0;
        
        return 1 + countLeft( root.left ) + countLeft( root.right );
    }
    
    public void insert()
    {
//      tree.add( 100 );
//      tree.add( 50 );
//      tree.add( 150 );
//      tree.add( 25 );
//      tree.add( 75 );
//      tree.add( 125 );
//      tree.add( 175 );
//      tree.add( 12 );
//      tree.add( 190 );
//      tree.add( 200 );
//      tree.add( 250 );
      
//      tree.addRecursive( tree.root, 100 );
//      tree.addRecursive( tree.root,  50 );
//      tree.addRecursive( tree.root,  150 );
//      tree.addRecursive( tree.root,  25 );
//      tree.addRecursive( tree.root,  75 );
//      tree.addRecursive( tree.root,  125 );
//      tree.addRecursive( tree.root,  175 );
//      tree.addRecursive( tree.root,  12 );
//      tree.addRecursive( tree.root,  190 );
//      tree.addRecursive( tree.root,  200 );
//      tree.addRecursive( tree.root,  250 );
      
      tree.insertRecursiveCool( 100 );
      tree.insertRecursiveCool(  50 );
      tree.insertRecursiveCool(  150 );
      tree.insertRecursiveCool(  25 );
      tree.insertRecursiveCool(  75 );
      tree.insertRecursiveCool(  125 );
      tree.insertRecursiveCool(  175 );
      tree.insertRecursiveCool(  12 );
      tree.insertRecursiveCool(  190 );
      tree.insertRecursiveCool(  200 );
      tree.insertRecursiveCool(  250 );
    }
      
}

class TreeNode {
    
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) { val = x; }
    
    @Override
    public String toString()
    {
        return String.valueOf( val );
    }
}

class Tree
{
    TreeNode root = null;
    
    /**
     * 
     */
    public Tree() {
        
    }
    
    public void add( int val )
    {
        if(root == null)
        {
            TreeNode node =  new TreeNode( val );
            this.root = node;
            return;
        }
        
        TreeNode trav = root;
        while( true )
        {
            if( val <= trav.val && trav.left == null )
            {
                trav.left = new TreeNode( val );
                break;
            }
                
            else if( val >trav.val && trav.right == null )
            {
                trav.right = new TreeNode( val );
                break;
            }
                
            else if (val <= trav.val)
                trav = trav.left;
            
            else
                trav = trav.right;
            
        }
    }
    
    public TreeNode addRecursive( TreeNode node, int val )
    {
        if(root == null)
        {
            node =  new TreeNode( val );
            this.root = node;
            return null;
        }
        
        if(node == null)
            return null;
        
        if(val <= node.val)
        {
            TreeNode rec = addRecursive( node.left, val );
            if(rec == null)
                node.left = new TreeNode( val );
            return node;
        }
        else
        {
            TreeNode rec = addRecursive( node.right, val );
            if(rec == null)
                node.right = new TreeNode( val );
            return node;
        }           
    }
    
    /* in this method, you think that the null node you reach after traversing left/right, to insert
     * a node, is basically like the root==null condition right at the beginning/first insert */
    public void insertRecursiveCool( int val )
    {
        root = insertRecursiveCool( this.root, val );
    }
    public TreeNode insertRecursiveCool( TreeNode root, int val )
    {
        if(root == null)
        {
            root = new TreeNode( val );
            return root;
        }
        
        if(val <= root.val)
            root.left = insertRecursiveCool( root.left, val );
        else
            root.right = insertRecursiveCool( root.right, val );
        return root;
    }
    
    public void inorder( TreeNode node )
    {
        if(node == null)
            return;
        
        inorder( node.left );
        System.out.println( node.val );
        inorder( node.right );
    }
}