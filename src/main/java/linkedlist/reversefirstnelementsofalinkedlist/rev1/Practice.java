/*
 * Solution1.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package linkedlist.reversefirstnelementsofalinkedlist.rev1;

import linkedlist.plusonelinkedlist_lc369.rev2.ListNode;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    
    ListNode head;
    
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        obj.head = new ListNode(1);
        obj.head.next = new ListNode(2);
        obj.head.next.next = new ListNode(3);
        obj.head.next.next.next = new ListNode(4);
        obj.head.next.next.next.next = new ListNode(5);
        obj.head.next.next.next.next.next = new ListNode(6);
        obj.head.next.next.next.next.next.next = new ListNode(7);
        
        ListNode reversedHead = obj.reverse(obj.head, 2);
        obj.print(reversedHead);
    }
    
    public ListNode reverse(ListNode head, int n)
    {
        ListNode p = head;
        ListNode q = head.next;
        ListNode r = head.next.next;
        
        for(int i = 0;i<n-1;i++)
        {
            q.next = p;
            p = q;
            q = r;
            r = r.next;
        }
        head.next = q;
        return p;
    }
    
    public void print(ListNode head)
    {
        while(head!=null)
        {
            System.out.print(head.val + " ");
            head = head.next;
        }
    }
}
