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
public class SolutionWithNOExtraSpace {
    
    public static void main(String[] args) {
        SolutionWithNOExtraSpace obj = new SolutionWithNOExtraSpace();
        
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
        
        // inserting nodes in the middle
        RandomListNode trav = head;
        while( trav != null )
        {
            RandomListNode newNode = new RandomListNode(trav.label);
            newNode.next = trav.next;
            trav.next = newNode;
            trav = trav.next.next;
        }
        
        // 1. taking care of random nodes
        trav = head;
        while(trav != null)
        {
            if(trav.random != null)
            {
                trav.next.random = trav.random.next;
            }
            trav = trav.next.next;
        }
        
        // 2. taking care of random nodes
        //    restoring the original nodes
        RandomListNode clonedNode = head.next;
        RandomListNode clonedNodeBackup = clonedNode;
        trav = head;
        while( clonedNode.next != null )
        {
            RandomListNode nextTrav = trav.next.next;
            RandomListNode nextClonedNode = clonedNode.next.next;
            
            trav.next = nextTrav;
            clonedNode.next = nextClonedNode;
            
            trav = nextTrav;
            clonedNode = nextClonedNode;
        }
        
        trav.next = null;
        return clonedNodeBackup;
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
