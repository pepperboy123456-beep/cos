/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.countofsmallernumbersafterself_lc315.rev1;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 * int metadata;//count of number of elements smaller than this number from the elements seen so far
 * 
 * If you go left, add +1 to metadata
 * If you go right, add +metadata to answer
 */
public class Solution {
    
    Tree tree;
    
    public Solution() {
        tree = new Tree();
    }
    
    public static void main(String[] args) {
        
        Solution obj = new Solution();
        
        int[] a = {5, 2, 6, 1};
//        int[] a = {-1, -1};
        
        System.out.println(obj.countSmaller(a));
    }
    
    public List<Integer> countSmaller(int[] a) {
        List<Integer> output = new ArrayList<>();
        
        for(int i = a.length-1; i>=0; i--)
            output.add(0, tree.insert(a[i]));
        
        return output;
    }
}

class Tree
{
    Node root;
    
    public Tree() {
        this.root = null;
    }
    
    public int insert(int data)
    {
        int count = 0;
        
        if(root == null)
        {
            root = new Node(data); 
        }
        else
        {
            Node trav = root;
            Node pretrav = null;
            
            while(trav != null)
            {
                pretrav = trav;
                
                if( data <= trav.data )
                {
                    trav.metadata++;
                    trav = trav.left;
                }
                
                else
                {
                    count += trav.metadata;
                    trav = trav.right;
                }
            }
            
            if(data <= pretrav.data)
                pretrav.left = new Node(data);
            else
                pretrav.right = new Node(data);
        }
        
        return count;
    }
}

class Node
{
    int data;
    int metadata;//count of number of elements smaller than this number from the elements seen so far
    Node left;
    Node right;
    
    public Node( int data ) {
        this.data = data;
        this.metadata = 1;
        this.left = null;
        this.right = null;
    }   
}
