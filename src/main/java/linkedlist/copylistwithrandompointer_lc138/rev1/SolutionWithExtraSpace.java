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

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class SolutionWithExtraSpace {
    public static void main(String[] args) {
        
    }
    
    public RandomListNode copyRandomList(RandomListNode head)
    {
        if(head == null)
            return null;
        
        RandomListNode trav = head;
        Hashtable<RandomListNode, RandomListNode> table = new Hashtable<>();
        table.put(head, new RandomListNode(head.label));
        
        while(trav != null)
        {
            RandomListNode clonedNode = table.get(trav);
            
            RandomListNode nextNode = trav.next;
            // System.out.println("nextNode : " + nextNode);
            if(nextNode != null)
            {
                if(table.containsKey(nextNode))
                {
                    clonedNode.next = table.get(nextNode);
                }
                else
                {
                    RandomListNode clonedNextNode = new RandomListNode(nextNode.label);
                    table.put(nextNode, clonedNextNode);
                    clonedNode.next = table.get(nextNode);
                }
            }
            
            RandomListNode randomNode = trav.random;
            // System.out.println("randomNode : " + randomNode);
            if(randomNode != null)
            {
                if(table.containsKey(randomNode))
                {
                    clonedNode.random = table.get(randomNode);
                }
                else
                {
                    RandomListNode clonedRandomNode = new RandomListNode(randomNode.label);
                    table.put(randomNode, clonedRandomNode);
                    clonedNode.random = table.get(randomNode);
                }
            }
                
            trav = trav.next;
            // System.out.println("going next : " + trav);
        }
        
        
        return table.get(head);
    }
}
