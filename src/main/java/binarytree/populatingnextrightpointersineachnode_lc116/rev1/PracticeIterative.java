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
package binarytree.populatingnextrightpointersineachnode_lc116.rev1;

/**
 * @author aftabhassan
 *
 */
public class PracticeIterative {
       
    TreeLinkNode root;
    
    /**
     * 
     */
    public PracticeIterative() {
        
        root = new TreeLinkNode(1);
        
        root.left = new TreeLinkNode(2);
        root.right = new TreeLinkNode(3);
        
        root.left.left = new TreeLinkNode(4);
        root.left.right = new TreeLinkNode(5);        
        root.right.left = new TreeLinkNode(6);
        
        root.left.right.left = new TreeLinkNode(7);
        root.left.right.right = new TreeLinkNode(8);
        root.right.left.right = new TreeLinkNode(9);
    }
    
    public static void main(String[] args) {
        PracticeIterative obj = new PracticeIterative();
        
        obj.connect(obj.root);
        System.out.println("hello");
    }
    
    public void connect(TreeLinkNode root) {
        if(root == null)
            return;
        
        TreeLinkNode startOfCurrentLevel = root;
        while(startOfCurrentLevel != null)
        {
            TreeLinkNode temp = startOfCurrentLevel;
            while(temp != null)
            {
                if(temp.left != null)
                    temp.left.next = temp.right;
                
                if(temp.right != null && temp.next != null)
                    temp.right.next = temp.next.left;
                
                temp = temp.next;
            }
            startOfCurrentLevel = startOfCurrentLevel.left;
        }
    }
}
