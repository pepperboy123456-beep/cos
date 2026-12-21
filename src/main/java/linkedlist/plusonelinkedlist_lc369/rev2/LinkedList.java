/*
 * LinkedList.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package linkedlist.plusonelinkedlist_lc369.rev2;

/**
 * @author aftabhassan
 *
 */
public class LinkedList {
    
    public ListNode head;
    public ListNode tail;
    
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        
        for(int i = 0;i<6;i++)
            ll.add(i+1);

        ll.print( ll.head );
    }
    
    public LinkedList() {
        head = null;
        tail = null;
    }
    
    public void add(int val)
    {
        if(head == null)
        {
            head = new ListNode(val);
            tail = head;
        }
        
        else
        {
            tail.next = new ListNode(val);
            tail = tail.next;
        }
    }
    
    public void print( ListNode trav )
    {
        while(trav != null)
        {
            System.out.print(trav.val + " ");
            trav = trav.next;
        }
        System.out.println("");
    }
}
