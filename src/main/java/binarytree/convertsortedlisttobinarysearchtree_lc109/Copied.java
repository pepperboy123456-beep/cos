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
public class Copied {
   
    private ListNode node;
    
    public static void main(String[] args) {
        ListNode head = new ListNode(0);        
        head.next = new ListNode(1);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(4);
        
        Copied obj = new Copied();
        
        System.out.println(obj.sortedListToBST(head));
    }
    
    public TreeNode sortedListToBST(ListNode head) {
        if(head == null){
            return null;
        }
        
        int size = 0;
        ListNode runner = head;
        node = head;
        
        while(runner != null){
            runner = runner.next;
            size ++;
        }
        
        return inorderHelper(0, size - 1);
    }

    public TreeNode inorderHelper(int start, int end){
        if(start > end){
            return null;
        }
        
        int mid = start + (end - start) / 2;
        TreeNode left = inorderHelper(start, mid - 1);
        
        TreeNode treenode = new TreeNode(node.val);
        treenode.left = left;
        node = node.next;

        TreeNode right = inorderHelper(mid + 1, end);
        treenode.right = right;
        
        return treenode;
    }
}
