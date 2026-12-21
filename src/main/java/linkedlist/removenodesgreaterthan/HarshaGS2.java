/*
 * Harsha.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package linkedlist.removenodesgreaterthan;

/**
 * @author aftabhassan
 *
 */
public class HarshaGS2 {
    

    public static void main(String[] args) {
        HarshaGS2 obj = new HarshaGS2();
     
        LinkedListNode head = obj.createInput();
        
//        obj.print(head);
        
        LinkedListNode output = obj.removeNodes(head, 3);
        obj.print(output);
    }
    
    public LinkedListNode removeNodes(LinkedListNode trav, int x) {

        if(trav == null)
            return null;
        
        LinkedListNode head = trav;
        LinkedListNode output = head;
        while(trav != null && trav.val > x)
        {
            trav = trav.next;
        }
        output = trav;
        trav = trav.next;
        
        LinkedListNode outputHead = output;
        while(trav != null)
        {
            if(trav.val <= x)
            {
                output.next = trav;
                output = trav;
            }
            trav = trav.next;
        }
        output.next = null;
        
        return outputHead;
    }

    public LinkedListNode createInput()
    {
        LinkedListNode head = new LinkedListNode(5);
        head.next = new LinkedListNode(1);
        head.next.next = new LinkedListNode(2);
        head.next.next.next = new LinkedListNode(3);
        head.next.next.next.next = new LinkedListNode(4);
        head.next.next.next.next.next = new LinkedListNode(5);
        head.next.next.next.next.next.next = new LinkedListNode(3);
        
        return head;
    }
    
    public void print(LinkedListNode head)
    {
        while(head != null)
        {
            System.out.println(head.val);
            head = head.next;
        }
    }
}

class LinkedListNode {
    int val;
    LinkedListNode next;
    
    public LinkedListNode( int x ) {
        this.val = x;
        this.next = null;
    }
    
    @Override
    public String toString()
    {
        return String.valueOf(val);
    }
};


