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
package binarytree.subtreeofanothertree_lc572.rev1;

import binarytree.revisit.TreeNode;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    
    TreeNode root1;
    TreeNode root2;
    
    public static void main(String[] args) {
        
        Practice obj = new Practice();
        
        // TREE 1           
        obj.root1 = new TreeNode(3);
        
        obj.root1.left = new TreeNode(4);
        obj.root1.right = new TreeNode(5);
        
        obj.root1.left.left = new TreeNode(1);
        obj.root1.left.right = new TreeNode(2);
        
        obj.root1.left.left.left = new TreeNode(0);
//        obj.root1 = new TreeNode(12);
  
        // TREE 2        
        obj.root2 = new TreeNode(4);

        obj.root2.left = new TreeNode(1);
        obj.root2.right = new TreeNode(2);
//        obj.root2 = new TreeNode(1);
        
        System.out.println(obj.isSubtree(obj.root1, obj.root2));
    }
    
    public boolean isSubtree(TreeNode main, TreeNode sub) {
        
        String serializedTreeMain = serialize(main);
        String serializedTreeSub = serialize(sub);
        
        if(serializedTreeMain.contains(serializedTreeSub))
            return true;
        return false;
    }
    
    // Inorder does not work because we want everything till the root to have the same
//    public String serialize(TreeNode root)
//    {
//        if(root == null)
//            return "#";
//        
//        String left = serialize(root.left);
//        String right = serialize(root.right);
//        
//        return left + root.val + right;
//    }
    
    // Preorder works but remember to add commas on either side of a root/left/right component
//    public String serialize(TreeNode root)
//    {
//        if(root == null)
//            return "#";
//        
//        String left = serialize(root.left);
//        String right = serialize(root.right);
//        
//        return "," + root.val + "," + left + "," + right + ",";
//    }
    
    // Postorder works but remember to add commas on either side of a root/left/right component
    public String serialize(TreeNode root)
    {
        if(root == null)
            return "#";
        
        String left = serialize(root.left);
        String right = serialize(root.right);
        
        return "," + left + "," + right + "," + root.val + ",";
    }
}
