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
public class AnotherMethod {

    Tree tree = new Tree();
    
    /**
     * 
     */
    public AnotherMethod() {
 
    }
    
    public static void main( String[] args ) {
        AnotherMethod obj = new AnotherMethod();
        
        obj.insert();
        for(int i = 1;i<13;i++)
        {
            int[] count = {0};
            System.out.println( obj.kthSmallest( obj.tree.root, i, count ) );
        }       
    }
    
    public TreeNode kthSmallest(TreeNode root, int k, int[] count) {
        
        if(root == null)
            return null;
        
        TreeNode recLeft = kthSmallest( root.left, k, count );
        count[0]++;
        if(count[0] == k)
            return root;
        TreeNode recRight = kthSmallest( root.right, k, count );
        
        if(recLeft != null)
            return recLeft;
        if(recRight != null)
            return recRight;
        return null;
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