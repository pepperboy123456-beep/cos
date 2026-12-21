/*
 * TreeTraversals.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.treetraversals;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;

import binarytree.revisit.Tree;
import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class TreeTraversals_6 {
    
    Tree tree;
    
    public TreeTraversals_6() {
        tree = new Tree();
    }
    
    public static void main(String[] args) {
        TreeTraversals_6 obj = new TreeTraversals_6();
        obj.insert();
        
//        obj.preOrderIterative();
//        obj.inOrderIterative();
        obj.postOrderIterative();
//        obj.bfsIterative();
    }   
    
 // traversals
    // preorder N L R
    public void preOrderIterative()
    {
        Stack<TreeNode> toDo = new Stack<>();
        
        toDo.add(tree.root);
        
        while(toDo.size() > 0)
        {
            TreeNode current = toDo.pop();
            System.out.println(current.getVal());
            if(current.getRight() != null)
                toDo.add(current.getRight());
            if(current.getLeft() != null)
                toDo.add(current.getLeft());
        }
    }
    public void preOrder( TreeNode node )
    {
        if( node == null)
            return;
        
        System.out.println(node.getVal());
        preOrder(node.getLeft());
        preOrder(node.getRight());
    }
    
    // inorder L N R
    public void inorder(TreeNode node)
    {
        if(node == null)
            return;
        
        inorder(node.getLeft());
        System.out.print(node.getVal() + " ");
        inorder(node.getRight());
    }
    public void inOrderIterative()
    {
        /*
         * For a given node,
         *  explore the left sub tree, and keep pushing to stack
         *  Once the left sub tree has been completely explored, print current node, and start exploring right sub tree
         *  Repeat process considering newly pushed node as 'given node'
         */
        Stack<TreeNode> toDo = new Stack<>();
        Set<TreeNode> visited = new HashSet<>();
        
        toDo.add(tree.root);visited.add(tree.root);
        while(toDo.size() > 0)
        {
            TreeNode node = toDo.peek();
            if(node.getLeft() != null && !visited.contains(node.getLeft()))
                toDo.push(node.getLeft());
            else
            {
                node = toDo.pop();
                visited.add(node);
                System.out.println(node.getVal());
                if(node.getRight() != null)
                    toDo.push(node.getRight());
            }
        }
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
    public void postOrderIterative()
    {
        Stack<TreeNode> toDo = new Stack<>();
        Set<TreeNode> visited = new HashSet<>();
        
        toDo.add(tree.root);
        while(toDo.size() > 0)
        {
            TreeNode node = toDo.peek();
            
            if(node.getLeft() != null && !visited.contains(node.getLeft()) )
            {
                toDo.add(node.getLeft());
            }
                
            else if(node.getRight() != null && !visited.contains(node.getRight()) )
            {
                toDo.add(node.getRight());
            }
               
            else
            {
                visited.add(toDo.pop());
                System.out.println(node.getVal());
            }
        }
    }
    /*
     * public void postOrderIterative()
    {
        Stack<TreeNode> toDo = new Stack<>();
        Set<TreeNode> visited = new HashSet<>();
        
        toDo.add(tree.root);
        while(toDo.size() > 0)
        {
            TreeNode root = toDo.peek();
            if( (root.right==null || visited.contains(root.right)) && ((root.left==null || visited.contains(root.left))))
            {
                root = toDo.pop();
                System.out.println(root.val);
                visited.add(root);
            }
            else
            {
                if(root.right != null && !visited.contains(root.right))
                    toDo.push(root.right);
                if(root.left != null && !visited.contains(root.left))
                    toDo.push(root.left);
            }
        }
    }
     */
    
    // breadth first traversal iterative
    public void bfsIterative()
    {
        if(tree.root == null)
            return;
        
        Queue<TreeNode> toDo = new LinkedList<>();
        
        toDo.add(tree.root);
        while(toDo.size() > 0)
        {
            TreeNode node = toDo.poll();
            System.out.println(node.getVal());
            
            if(node.getLeft()!=null)
                toDo.add(node.getLeft());
            if(node.getRight()!=null)
                toDo.add(node.getRight());
        }
    }
    
    // print nodes at a certain level
    public void printNodesAtACertainLevel( TreeNode node, int level, int k )
    {
        if(node == null)
            return;
        
        printNodesAtACertainLevel(node.getLeft(), level+1, k);
        if(level == k)
            System.out.println(node.getVal());
        printNodesAtACertainLevel(node.getRight(), level+1, k);
        
    }
    
    public void insert()
    {
//        int[] vals = {100, 50, 150, 25, 75, 125, 175, 12};
        int[] vals = {30, 40, 60, 20, 50, 35, 45};
        
        for(int i = 0;i<vals.length;i++)
            tree.insert(vals[i]);   
    }
}
