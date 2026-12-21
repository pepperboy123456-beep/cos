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
public class PrintAllPathsBottomUpRecursive {
    Tree tree;
    
    /**
     * 
     */
    public PrintAllPathsBottomUpRecursive() {
        // TODO Auto-generated constructor stub
        
    }
    
    public static void main( String[] args ) {
        PrintAllPathsBottomUpRecursive obj = new PrintAllPathsBottomUpRecursive();
        
        obj.constructTree();
        System.out.println( obj.printAllPaths(obj.tree.root) );
    }
     
    public ArrayList<ArrayList<TreeNode>> printAllPaths(TreeNode node)
    {
        if(node == null)
            return null;
        
        if(node.left == null && node.right == null)
        {
            ArrayList<ArrayList<TreeNode>> alal = new ArrayList<ArrayList<TreeNode>>();
            ArrayList<TreeNode> path = new ArrayList<TreeNode>();
            path.add( node );
            alal.add( path );
            return alal;
        }
        
        ArrayList<ArrayList<TreeNode>> recLeft = printAllPaths( node.left );
        ArrayList<ArrayList<TreeNode>> recRight = printAllPaths( node.right );
        ArrayList<ArrayList<TreeNode>> ret = new ArrayList<ArrayList<TreeNode>>();
        if(recLeft != null)
        { 
            for(int i = 0;i<recLeft.size();i++)
            {
                ArrayList<TreeNode> path = new ArrayList<>();
                path.addAll( recLeft.get( i ) );
                path.add( node );
                ret.add( path );
            }
        }
        
        if(recRight != null)
        {
            for(int i = 0;i<recRight.size();i++)
            {
                ArrayList<TreeNode> path = new ArrayList<>();
                path.addAll( recRight.get( i ) );
                path.add( node );
                ret.add( path );
            }
        }
             
        return ret;
    }
     
    public void constructTree()
    {
        tree = new Tree();
        
        /*
         *     1
         *       3
         *     2  4
         *         5
         */
//        tree.root = new TreeNode( 1 );
//        tree.root.right = new TreeNode( 3 );
//        tree.root.right.left = new TreeNode( 2 );
//        tree.root.right.right = new TreeNode( 4 );
//        tree.root.right.right.right = new TreeNode( 5 );  
        
        /*
         *               1
         *          5           2
         *      6       8     3   -1
         *  7    9   10              4
         *        11                   5
         */
        tree.root = new TreeNode( 1 );
        tree.root.left = new TreeNode( 5 );
        tree.root.right = new TreeNode( 2 );
        
        tree.root.left.left = new TreeNode( 6 );
        tree.root.left.right = new TreeNode( 8 );
        tree.root.right.left = new TreeNode( 3 );
        tree.root.right.right = new TreeNode( -1 );
        
        tree.root.left.left.left = new TreeNode( 7 );
        tree.root.left.left.right = new TreeNode( 9 );
        tree.root.left.right.left = new TreeNode( 10 );
        tree.root.right.right.right = new TreeNode( 4 );
        
        tree.root.left.left.right.right = new TreeNode( 11 );
        tree.root.right.right.right.right = new TreeNode( 5 );
    }
}
