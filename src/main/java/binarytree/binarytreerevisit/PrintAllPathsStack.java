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

import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class PrintAllPathsStack {
    Tree tree;
    
    /**
     * 
     */
    public PrintAllPathsStack() {
        // TODO Auto-generated constructor stub
        
    }
    
    public static void main( String[] args ) {
        PrintAllPathsStack obj = new PrintAllPathsStack();
        
        obj.constructTree();
        obj.printAllPaths();
    }
     
    public void printAllPaths()
    {
       Stack<TreeNode> toDo = new Stack<>();
       Set<TreeNode> visited = new HashSet<>();
       
       toDo.add(tree.root);
       visited.add( tree.root );
       
       while(toDo.size() > 0)
       {
           TreeNode current = toDo.peek();
           visited.add( current );
           
           if(current.left == null && current.right == null)
               printStack( toDo );
           
           if(current.left != null && !visited.contains( current.left ))
               toDo.add( current.left );
           
           if(!toDo.contains( current.left ) && current.right != null && !visited.contains( current.right ))
               toDo.add( current.right );
           
           /* making sure, both left and right nodes have been visited */
           if( ((current.left == null ) || (visited.contains( current.left ))) &&
                   ((current.right == null ) || (visited.contains( current.right )))){
               toDo.pop();
           }
       }   
    }
    public void printStack(Stack<TreeNode> stack)
    {
        while(stack.size() > 0)
        {
            System.out.print( stack.peek() );
        }
        System.out.println( "" );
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
        tree.root = new TreeNode( 1 );
        tree.root.right = new TreeNode( 3 );
        tree.root.right.left = new TreeNode( 2 );
        tree.root.right.right = new TreeNode( 4 );
        tree.root.right.right.right = new TreeNode( 5 );  
        
        /*
         *               1
         *          5           2
         *      6       8     3   -1
         *  7    9   10              4
         *        11                   5
         */
//        tree.root = new TreeNode( 1 );
//        tree.root.left = new TreeNode( 5 );
//        tree.root.right = new TreeNode( 2 );
//        
//        tree.root.left.left = new TreeNode( 6 );
//        tree.root.left.right = new TreeNode( 8 );
//        tree.root.right.left = new TreeNode( 3 );
//        tree.root.right.right = new TreeNode( -1 );
//        
//        tree.root.left.left.left = new TreeNode( 7 );
//        tree.root.left.left.right = new TreeNode( 9 );
//        tree.root.left.right.left = new TreeNode( 10 );
//        tree.root.right.right.right = new TreeNode( 4 );
//        
//        tree.root.left.left.right.right = new TreeNode( 11 );
//        tree.root.right.right.right.right = new TreeNode( 5 );
    }
}
