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
package linkedlist.copylistwithrandompointer_lc138.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        
        Practice obj = new Practice();
        
        RandomListNode node1 = new RandomListNode(1);
        RandomListNode node2 = new RandomListNode(2);
        RandomListNode node3 = new RandomListNode(3);
        RandomListNode node4 = new RandomListNode(4);
        
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = null;
        
        node1.random = node2;
        node2.random = node2;
        node3.random = node1;
        node4.random = node3;
        
        obj.print(obj.copyRandomList(node1));
    }
    
    public RandomListNode copyRandomList(RandomListNode head)
    {
        if(head == null)
            return null;
        
        RandomListNode trav = head;
        RandomListNode newHead = head;
        while(trav != null)
        {
            RandomListNode copyNode = new RandomListNode(trav.label);
            copyNode.next = trav.next;
            trav.next = copyNode;
            
            trav = trav.next.next;
        }
        
        trav = head;
        while(trav != null)
        {
            if(trav.random != null)
                trav.next.random = trav.random.next;
            
            if(trav.next != null)
                trav = trav.next.next;
        }
        
        newHead = head.next;
        trav = head;
        RandomListNode travCopy = trav.next;
        while(trav != null)
        {
            if(trav.next != null)
                trav.next = trav.next.next;
            
            if(travCopy.next != null)
                travCopy.next = travCopy.next.next;
            
            trav = trav.next;
            travCopy = travCopy.next;
        }
        
        return newHead;
    }
    
    public void print(RandomListNode node)
    {
        while(node != null)
        {
            System.out.println(node.label + " ");
            node = node.next;
        }
    }
}
