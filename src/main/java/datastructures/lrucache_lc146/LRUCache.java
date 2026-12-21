/*
 * LRUCache.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package datastructures.lrucache_lc146;

import java.util.Hashtable;

/**
 * @author aftabhassan
 * https://ideone.com/wvygbm
 * Use a hashmap with a doubly linked list; hashmap is for O(1) lookup
 * constructor, get and set are public, but append, remove are private
 * Also all members are private
 * The number of members in your map and list is always the same number
 */
public class LRUCache {
    
    private DoublyLinkedListNode head; // most recent
    private DoublyLinkedListNode tail; // distant ones
    private Hashtable<Integer, DoublyLinkedListNode> table;
    private int capacity;
    
    public LRUCache(int capacity) {
        this.capacity = capacity;
        head = null;
        tail = null;
        table = new Hashtable<>();
    }
    
    public static void main(String[] args) {
        
        /*
Last executed input:
["LRUCache","put","put","put","get","put","put","get","put","put","get","put","get","get","get","put","put","get","put","get"]
[[10],[7,28],[7,1],[8,15],[6],[10,27],[8,10],[8],[6,29],[1,9],[6],[10,7],[1],[2],[13],[8,30],[1,5],[1],[13,2],[12]]
     */
        LRUCache obj = new LRUCache(10);
                
        /*
         * (null|7,28|null) , 
(null|7,1|null) , 
(null|8,15|1) , (15|7,1|null) , 
-1
(null|8,15|1) , (15|7,1|null) , 
(null|10,27|15) , (27|8,15|1) , (15|7,1|null) , 
(null|8,10|27) , (10|10,27|1) , (10|7,1|null) , 
10
(null|8,10|27) , (10|10,27|1) , (10|7,1|null) , 
(null|6,29|10) , (29|8,10|27) , (10|10,27|1) , (10|7,1|null) , 
(null|1,9|29) , (9|6,29|10) , (29|8,10|27) , (10|10,27|1) , (10|7,1|null) , 
29
(9|6,29|9) , (29|1,9|10) , (29|8,10|27) , (10|10,27|1) , (10|7,1|null) , 
(null|10,7|29) , (7|6,29|9) , (29|1,9|10) , (29|8,10|1) , (10|7,1|null) , 

         */
        obj.put(7, 28);obj.prinLL();
        obj.put(7, 1);obj.prinLL();
        obj.put(8, 15);obj.prinLL();
        
        System.out.println(obj.get(6));obj.prinLL();
        
        obj.put(10, 27);obj.prinLL();
        obj.put(8, 10);obj.prinLL();
        
        System.out.println(obj.get(8));obj.prinLL();
                
        obj.put(6, 29);obj.prinLL();
        obj.put(1, 9);obj.prinLL();
        
        System.out.println(obj.get(6));obj.prinLL();
        
        obj.put(10, 7);obj.prinLL();
        
//        System.out.println(obj.get(1));
//        System.out.println(obj.get(2));
//        System.out.println(obj.get(13));
//        
//        obj.put(8, 30);
//        
//        obj.put(1, 5);
//        
//        System.out.println(obj.get(1));
//        
//        obj.put(13, 2);
//        
//        System.out.println(obj.get(12));
    }
    
    public int get(int key) {
        
        DoublyLinkedListNode getNode = table.get(key);
        
        // case 1 : node does not exist
        if(getNode == null)
            return -1;
        
        // case 2 : node is head
        if(getNode == head)
            return getNode.value;
        
        // case 3 : node is tail
        if(getNode == tail)
            tail = getNode.prev;
        
        // case 4 : node is some node from the middle
        getNode.prev.next = getNode.next;
        getNode.next = head;
        head = getNode;
        head.next.prev = head;
        return getNode.value;
    }
    
    // inserting is always at the head
    public void put(int key, int value) {
        
        DoublyLinkedListNode newNode = null;
        if(table.containsKey(key))
        {
            newNode = table.get(key);
            newNode.value = value;
            table.put(key, newNode);
            
            if(newNode == head)
                return;
            newNode.prev.next = newNode.next;
            newNode.next = head;
            head.prev = newNode;
            newNode.prev = null;
            head = newNode;
            return;
        }
            
        else
            newNode = new DoublyLinkedListNode(key, value);
        
        // case 2 : cache is full
        if(table.size() == capacity)
        {
            table.remove(tail.key);
            tail = tail.prev;
            if(tail != null)//capacity 1 condition
                tail.next = null;
        }
        
        // case 1 : nothing yet // adding this after previous, since it's possible that a capacity 1 cache
                                // was made to capacity 0 upon removal of tail
        if(head == null)
        {
            head = newNode;
            tail = newNode;
            table.put(key, head);
            return;
        }
        
            
        // case 3: : cache not empty not full
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
        table.put(key, newNode);  
    }
    
    public void prinLL()
    {
        DoublyLinkedListNode trav = head;
        while(trav!=null)
        {
            System.out.print(trav + " , ");
            trav = trav.next;
        }
        System.out.println("");
    }
}

class DoublyLinkedListNode{
    
    int key;
    int value;
    DoublyLinkedListNode next;
    DoublyLinkedListNode prev;
    
    /**
     * 
     */
    public DoublyLinkedListNode( int key, int value ) {
        this.key = key;
        this.value = value;
        this.next = null;
        this.prev = null;
    }
    
    @Override
    public String toString()
    {
        DoublyLinkedListNode prevNode = this.prev;
        DoublyLinkedListNode nextNode = this.next;
        String prevPart = (prevNode==null?"null":String.valueOf(prevNode.value));
        String nextPart = (nextNode==null?"null":String.valueOf(nextNode.value));
        return "(" + prevPart+"|"+key+","+value+"|" + nextPart+")";
        
    }
}
