/*
 * HeapSort.java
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

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * @author aftabhassan
 * Heap sort is basically doing extractMax n times
 * To sort in ascending order, you need a max heap, to sort in descending order, you need a min heap
 * This is because, once you swap, you're putting at the end,
 * so it's almost like a stack - in reverse order 
 *
 */
public class HeapSort {
    
    MaxHeap maxHeap;
    
    public HeapSort() {
        maxHeap = new MaxHeap();
    }
    
    public static void main(String[] args) {
        HeapSort obj = new HeapSort();
        
        int[] a = new int[10];
        
        for(int i = 0;i<10;i++)
            a[i] = (int)(Math.random()*10);
        System.out.println("Heap sort using aftab heap");
        obj.print(a);
        obj.heapSort(a);
        obj.print(a);
        
        for(int i = 0;i<10;i++)
            a[i] = (int)(Math.random()*10);
        System.out.println("Heap sort using Priority Queue");
        obj.print(a);
        obj.heapSortUsingPriorityQueue(a);
        obj.print(a);
    }
    
    public void heapSort( int[] a )
    {
        for(int i = 0;i<a.length;i++)
            maxHeap.insert(a[i]);
        
        int originalSize = maxHeap.size;
        while(maxHeap.size>0)
            maxHeap.extractMax();
        maxHeap.size = originalSize;
        
        for(int i = 0;i<maxHeap.size;i++)
            a[i] = maxHeap.al.get(i);
    }
    
    public void heapSortUsingPriorityQueue( int[] a )
    {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>( a.length, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b)
            {
                return a-b;
            }
        });
        
        for(int i = 0;i<a.length;i++)
            maxHeap.add(a[i]);
        
        int i = 0;
        while(maxHeap.size() > 0)
        {
            a[i++] = maxHeap.poll();
        }
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print( a[i] + " ");
        System.out.println("");
    } 
}
