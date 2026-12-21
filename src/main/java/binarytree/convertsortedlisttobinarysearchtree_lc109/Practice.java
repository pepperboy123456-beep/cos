/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.convertsortedlisttobinarysearchtree_lc109;

import binarytree.binarytreerevisit.TreeNode;
import linkedlist.plusonelinkedlist_lc369.rev2.ListNode;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    
    // This pointer helps us to go in inorder fashion
    // We are creating nodes in inorder fashion, as opposed to same question in input in array format,
    // where we are doing preorder 
    public ListNode current;
    
    public static void main(String[] args) {
        ListNode head = new ListNode(0);        
        head.next = new ListNode(1);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(4);
        
        Practice obj = new Practice();
        
        System.out.println(obj.sortedListToBST(head));
    }
    
    public TreeNode sortedListToBST(ListNode head) {
        if(head == null)
            return null;
        
        int nodes = 0;
        ListNode trav = head;
        while(trav != null)
        {
            nodes++;
            trav = trav.next;
        }
        ListNode[] headArray = new ListNode[1];
        headArray[0] = head;
        TreeNode root = sortedListToBST(headArray, 0, nodes);
        return root;
    }
    public TreeNode sortedListToBST(ListNode[] headArray, int low, int high) {
        if( (low > high) || headArray[0]==null )
            return null;
        
        int mid = low + (high-low)/2;
        
        TreeNode left = sortedListToBST(headArray, low, mid-1);
        TreeNode root = new TreeNode(headArray[0].val);headArray[0] = headArray[0].next;
        root.left = left;
        TreeNode right = sortedListToBST(headArray, mid+1, high);
        root.right = right;
        
        return root;
    }
}
