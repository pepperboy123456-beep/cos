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
package linkedlist.linkedlistcycle_lc141.rev1;

import linkedlist.plusonelinkedlist_lc369.rev2.ListNode;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        
    }
    
    public boolean hasCycle(ListNode head) {
        
        if(head == null)
            return false;
        
        ListNode slow = head;
        ListNode fast = head;
        
        while(true)
        {
            slow = slow.next;
            if(slow == null)
                return false;
            
            fast = fast.next;
            if(fast == null)
                return false;
            fast = fast.next;
            if(fast == null)
                return false;
            
            if(slow == fast)
                return true;
        }
    }
}
