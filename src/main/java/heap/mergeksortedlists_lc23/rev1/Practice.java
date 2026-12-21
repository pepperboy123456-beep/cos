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
package heap.mergeksortedlists_lc23.rev1;

import java.util.Comparator;
import java.util.PriorityQueue;

import linkedlist.plusonelinkedlist_lc369.rev2.ListNode;

/**
 * @author aftabhassan
 *
 */
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
public class Practice {
    
    public static void main(String[] args) {
        ListNode a = new ListNode(1);
        a.next = new ListNode(5);
        a.next.next = new ListNode(9);
        
        ListNode b = new ListNode(3);
        b.next = new ListNode(4);
        b.next.next = new ListNode(10);
        b.next.next.next = new ListNode(11);
        
        ListNode c = new ListNode(2);
        c.next = new ListNode(6);
        c.next.next = new ListNode(7);
        c.next.next.next = new ListNode(8);
        
        ListNode[] lists = {a, b, c};
        
        Practice obj = new Practice();
        obj.print(obj.mergeKLists(lists));        
    }
    
    public ListNode mergeKLists(ListNode[] lists) {

        if(lists == null || lists.length == 0)
            return null;
  
        PriorityQueue<ListNode> minHeap = new PriorityQueue<ListNode>(lists.length, new Comparator<ListNode>(){
            @Override
            public int compare(ListNode o1, ListNode o2) {
                return o1.val - o2.val;
            }            
        });
        
        for(int i = 0;i<lists.length;i++)
        {
            if(lists[i] != null)
                minHeap.add(lists[i]);
        }
                   
        ListNode trav = null;
        ListNode output = null;
        while(minHeap.size() > 0)
        {
            ListNode node = minHeap.poll();
            if(output == null)
            {
                output = node;
                trav = node;
            }                
            else
            {
                trav.next = node;
                trav = node;
            }
            
            if(node.next != null)
                minHeap.add(node.next);
        }
        
        return output;
    }
    
    public void print(ListNode head)
    {
        ListNode trav = head;
        while(trav != null)
        {
            System.out.print(trav.val + " ");
            trav = trav.next;
        }
    }
}
