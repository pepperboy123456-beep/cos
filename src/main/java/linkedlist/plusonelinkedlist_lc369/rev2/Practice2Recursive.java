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
public class Practice2Recursive {
    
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
        
        Practice2Recursive obj = new Practice2Recursive();
        ListNode output = obj.plusOne(ll.head);
        
        ll.print( output );
    }
    
    public ListNode plusOne(ListNode head) {
        int carry = plusOneHelper(head);
        
        if(carry == 1)
        {
            ListNode newHead = new ListNode(1);
            newHead.next = head;
            return newHead;
        }
        return head;
    }
    
    public int plusOneHelper(ListNode head) {
        if(head == null)
            return 1;
        
        int next = plusOneHelper(head.next);
        int sum = head.val + next;
        head.val = sum%10;
        
        return sum/10;
    }
}
