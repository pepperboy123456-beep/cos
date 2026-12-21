/*
 * Iterative.java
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
public class Practice2Iterative {
    
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
//        ll.add(1);
//        ll.add(2);
//        ll.add(3);
        
//        ll.add(9);
        
//        ll.add(1);
//        ll.add(2);
//        ll.add(9);
        
        ll.add(8);
        ll.add(9);
        ll.add(9);
        ll.add(9);

        ll.print( ll.head );
        
        Practice2Iterative obj = new Practice2Iterative();
        ListNode output = obj.plusOne(ll.head);
        
        ll.print( output );
    }
    
    public ListNode plusOne(ListNode head) {
        ListNode start = head;
        ListNode end = head;
        ListNode trav = head;
        
        while(trav != null)
        {
            if(trav.val != 9)
                start = trav;
            end = trav;
            
            trav = trav.next;
        }
        
        if(end.val == 9)
        {
            if(start.val != 9)
            {
                start.val++;
                trav = start.next;
                while(trav != null)
                {
                    trav.val = 0;
                    trav = trav.next;
                }
                return head;
            }
            else
            {
                ListNode newHead = new ListNode(1);
                newHead.next = head;
                trav = start;
                while(trav != null)
                {
                    trav.val = 0;
                    trav = trav.next;
                }
                return newHead;
            }
        }
        else
        {
            start.val++;
            return head;
        }        
    }
}
