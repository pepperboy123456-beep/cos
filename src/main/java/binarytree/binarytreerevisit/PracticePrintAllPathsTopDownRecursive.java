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
public class PracticePrintAllPathsTopDownRecursive {
    TreeNode root;
    
    public static void main( String[] args ) {
        PracticePrintAllPathsTopDownRecursive obj = new PracticePrintAllPathsTopDownRecursive();
        
        obj.root = new TreeNode(1);
        
        obj.root.left = new TreeNode(2);
        obj.root.right = new TreeNode(3);
        
        obj.root.left.left = new TreeNode(4);
        obj.root.left.right = new TreeNode(5);
        
        obj.root.right.left = new TreeNode(6);
        
        System.out.println(obj.printAllPaths(obj.root));
    }
    
    public ArrayList<ArrayList<Integer>> printAllPaths(TreeNode root)
    {        
        if(root == null)
            return null;
        
        ArrayList<ArrayList<Integer>> output = new ArrayList<>();
        
        printAllPaths(root, new ArrayList<>(), output);
        
        return output;
    }
    
    public void printAllPaths(TreeNode root, ArrayList<Integer> path, ArrayList<ArrayList<Integer>> output)
    {
        if(root == null)
            return;
        
        if(root.left == null && root.right == null)
        {
            path.add(root.val);
            
            ArrayList<Integer> outputHere = new ArrayList<>();
            outputHere.addAll(path);
            output.add(outputHere);
            
            path.remove(path.size()-1);
            return;
        }
        
        path.add(root.val);
        printAllPaths(root.left, path, output);
        printAllPaths(root.right, path, output);
        path.remove(path.size()-1);
    }
}
