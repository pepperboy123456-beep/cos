/*
 * MaxHeap.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package heap.basics;

import java.util.ArrayList;

/**
 * @author aftabhassan
 *
 */
public class MaxHeap {
    
    ArrayList<Integer> al = new ArrayList<>();
    int size = 0;
        
    public MaxHeap()
    {
        
    }
    
    public static void main(String[] args) 
    {
        MaxHeap obj = new MaxHeap();
        
        /* Test insert ==> siftUp 
         * In insert, you initially insert the new element as the last element.
         * At worst, it's correct position is indeed the last element, it cannot be worse than that,
         * but could be better, so you try to siftUp */
//        obj.insert(7);
//        obj.insert(4);
//        obj.insert(3);
//        obj.insert(8);
//        obj.insert(5);
//        obj.insert(1);
//        obj.insert(2);
//        obj.insert(6);
//        obj.print();
                
        /* Test extractMax in a MaxHeap / Delete root ==> SiftDown
         * In delete, you initially insert the last element as the root. At best, it could be the new root,
         * but cannot be greater than that, so you try and siftDown */
//        for(int i = 0;i<10;i++)
//            obj.insert(i);
//        obj.print();
//        System.out.println("Extracted : " + obj.extractMax());
//        obj.print();
//        System.out.println("Extracted : " + obj.extractMax());
//        obj.print();
//        System.out.println("Extracted : " + obj.extractMax());
//        obj.print();
//        System.out.println("Extracted : " + obj.extractMax());
//        obj.print();
//        System.out.println("Extracted : " + obj.extractMax());
//        obj.print();
//        System.out.println("Extracted : " + obj.extractMax());
//        obj.print();
//        System.out.println("Extracted : " + obj.extractMax());
//        obj.print();
//        System.out.println("Extracted : " + obj.extractMax());
//        obj.print();
//        System.out.println("Extracted : " + obj.extractMax());
//        obj.print();
//        System.out.println("Extracted : " + obj.extractMax());
//        obj.print();
//        System.out.println("Extracted : " + obj.extractMax());
//        obj.print();
        
        /* Test heapify ==> siftDown */
//        obj.al.add(4);
//        obj.al.add(3);
//        obj.al.add(2);
//        obj.al.add(1);
//        obj.al.add(5);
//        obj.al.add(6);
//        obj.heapify();
//        obj.print();
        
        /* Test decreaseKey ==> siftDown */
//        for(int i = 0;i<10;i++)
//          obj.insert(i);
//        obj.print();
//        obj.decreaseKey(1, 0);
//        obj.print();
        
        /* Test increaseKey ==> siftUp */
//        for(int i = 0;i<10;i++)
//            obj.insert(i);
//        obj.print();
//        obj.increaseKey(3, 100);
//        obj.print();

        /* Test delete random element at given position - */
//        for(int i = 0;i<10;i++)
//            obj.insert(i);
//        obj.print();
//        obj.deleteRandomElement(3);
//        obj.print();

    }
    
    // sift down
    // 1. Heapify - bubble down
    // This is heapify for all indices
    public void heapify()
    {
        size = (size>0)?size:al.size();
        for(int i = (size-1)/2;i>=0;i-- )
        {
            bubbleDown(i);
        }
    }
    public void bubbleDown(int i)
    {
        int left = i*2+1;
        int right = i*2+2;
        int next = i;
        if(left<size && al.get(left) > al.get(i))
            next = left;
        if(right<size && al.get(right) > al.get(next))
            next = right;
        if(next!=i)
        {
            swap(next, i);
            bubbleDown(next);
        }
                
    }
    
    //  2. Insert - bubble up
    // sift up operation
    // in bubble up, you only look at the parent, no left right etc
    public void insert(int val)
    {
        al.add(val);
        size++;

        bubbleUp(size-1);
    }
    public void bubbleUp( int pos )
    {
        int parent = (pos-1)/2;
        while(parent >= 0 && al.get(parent) < al.get(pos))
        {
            swap(parent, pos);
            pos = parent;
            parent = (parent-1)/2;
        }
    }
            
    // 3. Delete/extract max - bubble down
    // extractMax is another term for delete
    // extract the root of the heap, and heapify
    public Integer extractMax()
    {
        if(size == 0)
            return null;
        
        int val = al.get(0);
        swap(size-1, 0);
        size--;
        bubbleDown(0);
        
        return val;
    }
    
    // 4. Increase key - bubble up in max heap
    // Since this is a max heap and we're increasing key,
    // the ones it affects is the ones above, since if this is already larger than the ones below.
    // it will only continue to be larger on increasing the key even more
    // Since this is a max heap, this is a sift up operation
    public void increaseKey( int pos, int val )
    {
        al.set(pos, val);
        bubbleUp(pos);
    }
    
    // 5. Decrease Key - bubble down in max heap
    // Since this is a max heap, and we're decreasing key, the elements above are good.
    // On decreasing the key further, they will still continue to be larger, but can't say the same about the
    // elements below
    // this is a sift down operation
    // Since this is a max heap, and the smallest elements are expected to be, at the leaves,
    // this is a sift down operation
    public void decreaseKey( int pos, int val )
    {
        al.set(pos, val);
        bubbleDown(pos);
    }
    
    // 6. delete random element - if position given, then replace with last element, and bubble down
    public void deleteRandomElement( int pos )
    {
        swap(size-1, pos);
        size--;
        bubbleDown(pos);
    }
    
    // 7. Search - O(n)
    public void search( int key )
    {
        // have to linearly scan
        // O(n)
    }
    
    public void print()
    {
        for(int i = 0;i<size;i++)
            System.out.print(al.get(i) + " ");
        System.out.println("");
    }
    
    public void swap(int i, int j)
    {
        int t = al.get(i);
        al.set(i, al.get(j));
        al.set(j, t);
    }
}
