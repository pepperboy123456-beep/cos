/*
 * ExtraStorage.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.minimumabsolutedifferenceinbst_lc530.rev1;

import binarytree.revisit.Tree;
import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class CopiedUpperBoundLowerBound {
    
    int minDiff = Integer.MAX_VALUE;
    
    public static void main(String[] args) {
        CopiedUpperBoundLowerBound obj = new CopiedUpperBoundLowerBound();
        
        obj.test();
    }
    
    public void test()
    {
        Tree tree = new Tree();
        
        int[] a = {100,50,150,25,75,125,175,10,60,80,160,5,15};
        
        for(int i = 0;i<a.length;i++)
        {
            System.out.println("inserting " + a[i]);
            tree.insert(a[i]);
        }
                      
        System.out.println(getMinimumDifference(tree.root));
    }
    
    public int getMinimumDifference(TreeNode root) {
        helper(root,Integer.MIN_VALUE,Integer.MAX_VALUE);
        return minDiff;
    }
    
    private void helper(TreeNode curr, int lb, int rb){
        if(curr==null) return;
        if(lb!=Integer.MIN_VALUE){
            minDiff = Math.min(minDiff,curr.val - lb);
        }
        if(rb!=Integer.MAX_VALUE){
            minDiff = Math.min(minDiff,rb - curr.val);
        }
        helper(curr.left,lb,curr.val);
        helper(curr.right,curr.val,rb);
    }
}
