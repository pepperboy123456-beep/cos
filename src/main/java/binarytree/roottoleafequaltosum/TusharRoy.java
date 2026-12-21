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
package binarytree.roottoleafequaltosum;

import java.util.ArrayList;
import java.util.List;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class TusharRoy {
    
    TreeNode root;
    
    public static void main(String[] args) {
        
        TusharRoy obj = new TusharRoy();
        
//        obj.root = new TreeNode(10);
//        obj.root.left = new TreeNode(16);
//        obj.root.right = new TreeNode(5);
//        obj.root.left.right = new TreeNode(-3);
//        obj.root.right.left = new TreeNode(6);
//        obj.root.right.right = new TreeNode(11);
//        obj.root.left.right.left = new TreeNode(3);
        
        obj.root = new TreeNode(10);
        obj.root.left = new TreeNode(16);
        obj.root.right = new TreeNode(16);
        
        List<TreeNode> result = new ArrayList<>();
        boolean r = obj.printPath(obj.root, 26, result);
        if(r){
            result.forEach(node -> System.out.print(node.val + " "));
        }else{
            System.out.println("No path for sum " + 26); 
        }
    }
    
    // https://www.youtube.com/watch?v=Jg4E4KZstFE
    public boolean printPath(TreeNode root, int sum, List<TreeNode> path){
        if(root == null){
            return false;
        }

        if(root.left == null && root.right == null){
            if(root.val == sum){
                path.add(root);
                return true;
            }else{
                return false;
            }
        }
        if(printPath(root.left, sum-root.val, path) || printPath(root.right, sum - root.val, path)){
            path.add(root);
            return true;
        }
        return false;
    }
    
}
