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
public class BachelorsMajorProjectProblem {
    public static void main(String[] args) {
        
        RandomListNode node1 = new RandomListNode(1);
        RandomListNode node2 = new RandomListNode(2);
        RandomListNode node3 = new RandomListNode(3);
        RandomListNode node4 = new RandomListNode(4);
        
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = null;
        
        System.out.println("node1.next=="+node1.next+",node2=="+node2);    
        node2 = node4;
        System.out.println("node1.next=="+node1.next+",node2=="+node2);
        
        System.out.println("Basically, in Java, the BachelorsMajorProjectProblem does not arise, that was only in C");
    }
    
}
