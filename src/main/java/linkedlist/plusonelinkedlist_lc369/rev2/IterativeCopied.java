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
public class IterativeCopied {
    
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
//        ll.add(1);
//        ll.add(2);
//        ll.add(3);
        
        ll.add(9);

        ll.print( ll.head );
        
        IterativeCopied obj = new IterativeCopied();
        ListNode output = obj.plusOne(ll.head);
        
        ll.print( output );
    }
    
    public ListNode plusOne(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode i = dummy;
        ListNode j = dummy;
        
        /* finding the first digit from the end that is non-zero */
        while (j.next != null)
        {
            j = j.next;
            if (j.val != 9)
            {
                i = j;
            }
        }
        
        if (j.val != 9)
        {
            j.val++;
        }
        else
        {
            i.val++;
            i = i.next;
            while (i != null)
            {
                i.val = 0;
                i = i.next;
            }
        }
        
        if (dummy.val == 0) {
            return dummy.next;
        }
        
        return dummy;
    }
}
