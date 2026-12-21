/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package linkedlist.removelinkedlistelements_lc203;

import linkedlist.plusonelinkedlist_lc369.rev2.ListNode;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        
    }
    
    public ListNode removeElements(ListNode head, int val) {
        
        if(head == null)
            return null;
        
        ListNode trav = head;
        ListNode newHead = head;
        while(trav!=null && trav.val == val)
            trav = trav.next;
        newHead = trav;
        
        while(trav != null && trav.next!=null)
        {
            if(trav.next.val == val)
                trav.next = trav.next.next;
            else
                trav = trav.next;                
        }
        
        return newHead;
    }
}
