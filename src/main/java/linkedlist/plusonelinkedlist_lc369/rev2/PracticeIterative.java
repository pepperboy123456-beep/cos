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
package linkedlist.plusonelinkedlist_lc369.rev2;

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
public class PracticeIterative {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.add(9);
        ll.add(9);
        ll.add(9);
        
//        ll.add(1);        
//        ll.add(2);
//        ll.add(3);
        
//        ll.add(1);
//        ll.add(9);
//        ll.add(9);

        ll.print( ll.head );
        
        PracticeIterative obj = new PracticeIterative();
        ListNode output = obj.plusOne(ll.head);
        
        ll.print( output );
    }
    
    public ListNode plusOne(ListNode head) {
        
        ListNode start = head;
        ListNode end = head;
        
        /* start points to the last digit from the end which is not a 1 
         * end points to the last digit */
        while(end.next != null)
        {
            if(end.val != 9)
                start = end;
            end = end.next;
        }
        
        if(end.val == 9)
        {
            // Case 1 : 999
            if(start.val == 9)
            {
                ListNode newHead = new ListNode(1);
                ListNode trav = head;
                while(trav != null)
                {
                    trav.val = 0;
                    trav = trav.next;
                }
                newHead.next = head;
                head = newHead;
            }
            
            // Case 2 : 129
            else
            {
                start.val++;
                end = start.next;
                while(end != null)
                {
                    end.val = 0;
                    end = end.next;
                }
            }
        }
        /* Case 3 : 123 */
        else
        {
            end.val++;
        }
        
        return head;
    }
}
