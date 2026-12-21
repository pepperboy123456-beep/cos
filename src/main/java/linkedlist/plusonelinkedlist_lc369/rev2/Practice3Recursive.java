/*
 * Practice.java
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
public class Practice3Recursive {
    public static void main(String[] args) {
        
    }
    
    public ListNode plusOne(ListNode head) {
        if(head == null)
            return null;
        int val = plusOneHelper(head);
        if(val == 1)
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
        
        int sum = head.val + plusOneHelper(head.next);
        head.val = sum%10;
        return sum/10;
    }
}

