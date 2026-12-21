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
package binarytree.countofsmallernumbersafterself_lc315.rev1;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class AftabWithoutMetadataOptimization {
    TTree tree;
    
    public AftabWithoutMetadataOptimization() {
        this.tree = new TTree();
    }
    
    public static void main(String[] args) {
        AftabWithoutMetadataOptimization obj = new AftabWithoutMetadataOptimization();
        
        int[] a = {5, 2, 6, 1};
        
        System.out.println(obj.countSmaller(a));
    }
    
    public List<Integer> countSmaller(int[] a) {
        List<Integer> output = new ArrayList<>();
        
        for(int i = a.length-1;i>=0;i--)
        {
            output.add( 0, tree.insert(a[i]) );
        }
        
        return output;
    }
}

class TreeNode
{
    int val;
    TreeNode left;
    TreeNode right;
    
    public TreeNode( int val ) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
    
    @Override 
    public String toString()
    {
        return String.valueOf(val) + " ";
    }
}

class TTree
{
    TreeNode root;
    
    public TTree() {
        this.root = null;
    }
    
    public int insert(int val)
    {
        int count = 0;
        
        TreeNode node = new TreeNode(val);
        if(root == null)
        {
            root = node;
            return 0;
        }
            
        TreeNode trav = root;
        TreeNode preTrav = null;
        while(trav != null)
        {
            preTrav = trav;
            
            if(val > trav.val)
            {
                count += countChildren(trav.left);
                trav = trav.right;
                count++;
            }
            else
                trav = trav.left;
        }
        
        if(val > preTrav.val)
            preTrav.right = node;
        else
            preTrav.left = node;
        
        return count;
    }
    
    public int countChildren( TreeNode node )
    {
        if(node == null)
            return 0;
        
        return 1 + countChildren(node.left) + countChildren(node.right);
    }
}
