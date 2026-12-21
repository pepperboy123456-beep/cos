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
public class Practice3Iterative {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
//      ll.add(1);
//      ll.add(2);
//      ll.add(3);
      
//        ll.add(9);
      
//      ll.add(1);
//      ll.add(2);
//      ll.add(9);
      
//      ll.add(8);
//      ll.add(9);
//      ll.add(9);
//      ll.add(9);
        
//        [8,8,5,0,5,1,9,7]
        ll.add(2);
        ll.add(4);
        ll.add(9);
        ll.add(3);
        ll.add(9);

//      ll.print( ll.head );
      
      Practice3Iterative obj = new Practice3Iterative();
      ListNode output = obj.plusOne(ll.head);
      
      ll.print( output );
    }
    
    public ListNode plusOne(ListNode head) {
        if(head == null)
            return null;
        
        ListNode start = head;
        ListNode end = head;
        // while(start.next!=null && start.next.val != 9)
        //     start = start.next;        
        // while(end.next != null)
        //     end = end.next;
        
        // Note : This is important, start is the last node from the end that is not 9
        ListNode trav = head;
        while(trav != null)
        {
            if(trav.val != 9)
                start = trav;
            end = trav;
            
            trav = trav.next;
        }
        
//        if(start == end)//then clearly end is not 9, since start can never be 9 : Naive: input ll.add(9), then start is at 9
//        if(start==end && start.val != 9)
        if(end.val != 9)
        {
            end.val++;
            return head;
        }
            
        else
        {
            if(start.val == 9)
            {
                ListNode output = new ListNode(1);
                output.next = head;
                trav = start;
                while(trav != null)
                {
                    trav.val = 0;
                    trav = trav.next;
                }
                return output;
            }
            else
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
