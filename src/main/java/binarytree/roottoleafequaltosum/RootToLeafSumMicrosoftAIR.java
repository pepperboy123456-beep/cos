/*
 * RootToLeafsum.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.roottoleafequaltosum;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class RootToLeafSumMicrosoftAIR {
    TreeNode root;
    
    public static void main(String[] args) {
        
        RootToLeafSumMicrosoftAIR obj = new RootToLeafSumMicrosoftAIR();
        
        obj.root = new TreeNode(10);
        
        obj.root.left = new TreeNode(16);
        obj.root.right = new TreeNode(5);
        
        obj.root.left.left = new TreeNode(-2);
        obj.root.left.right = new TreeNode(-3);
        obj.root.right.left = new TreeNode(6);
        obj.root.right.right = new TreeNode(11);
        
        System.out.println(obj.containsPathWithGivenSum(obj.root, 26));
    }
    
    // This is perfectly working code.
    // This whole
    // if(root.left == null && root.right == null){
    //    if(root.val == sum){
    // is needed, only if the question (not problem) is to return only ONE single path where
    // the path sum equals the target, even though there may be multiple paths.
    // In such a case, if you went all the way, upto null, and compared sum to 0, you would count
    // the last node, twice
    public boolean containsPathWithGivenSum(TreeNode root, int sum)
    {
        if(root == null)
        {
            if(sum == 0)
                return true;
            return false;
        }
        
        boolean left = containsPathWithGivenSum(root.left, sum-root.val);
        boolean right = containsPathWithGivenSum(root.right, sum-root.val);
        
        return left||right;
    }
}
