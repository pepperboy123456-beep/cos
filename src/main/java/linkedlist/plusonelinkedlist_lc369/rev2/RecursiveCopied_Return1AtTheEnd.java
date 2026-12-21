/*
 * RecursiveCopied.java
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
public class RecursiveCopied_Return1AtTheEnd {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.add(1);
        ll.add(9);

        ll.print( ll.head );
        
        RecursiveCopied_Return1AtTheEnd obj = new RecursiveCopied_Return1AtTheEnd();
        ListNode output = obj.plusOne(ll.head);
        
        ll.print( output );
    }
    
    public ListNode plusOne(ListNode head) {
        if( plusOneHelper(head) == 0){
            return head;
        }else{
            ListNode newHead = new ListNode(1);
            newHead.next = head;
            return newHead;
        }
    }
    
    public int plusOneHelper(ListNode head) {
        if(head == null)
            return 1;//this is the 1 that is returned at the end, hacked as carry
        
        int carry = plusOneHelper(head.next);
        int val = head.val + carry;
        
        if((val / 10) == 0)
        {
            head.val = val;
            return 0;
        }
            
        else
        {
            head.val = val%10;
            return 1;
        }
    }
}
