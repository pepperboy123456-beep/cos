/*
 * PrintAllPaths.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.binarytreerevisit;

import java.util.ArrayList;

/**
 * @author aftabhassan
 *
 */
public class PrintAllPathsTopDownRecursive {
    TreeNode root;
    
    public static void main( String[] args ) {
        PrintAllPathsTopDownRecursive obj = new PrintAllPathsTopDownRecursive();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        
        obj.root.right.left = new TreeNode(6);
        
        obj.printAllPaths(new ArrayList<TreeNode>(), obj.root);
    }
     
    public void printAllPaths(ArrayList<TreeNode> path, TreeNode node)
    {
        if(node == null)
            return;
        
        if(node.left == null && node.right == null)
        {
            path.add( node );
            printPath( path );
            path.remove( path.size()-1 );
            return;
        }
        
        path.add( node );
        printAllPaths( path, node.left );
        printAllPaths( path, node.right );
        
        //backtrack
        path.remove( path.size()-1 );
        return;
    }
    public void printPath(ArrayList<TreeNode> path)
    {
        for(TreeNode node : path)
            System.out.print( node );
        System.out.println( "" );
    }
}
