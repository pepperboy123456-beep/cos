/*
 * FindTopKElementInAStream.java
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
 *
 */
public class HeapSortUsingPQPractice {
        
    public static void main(String[] args) {
        HeapSortUsingPQPractice obj = new HeapSortUsingPQPractice();
    
        int[] a = new int[10];
        for(int i = 0;i<a.length;i++)
            a[i] = (int)(Math.random()*100);             
        
        obj.sort(a);
    }
    
    public void sort(int[] a)
    {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<Integer>(a.length, new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b)
            {
                if(a < b)
                    return -1;
                else if(a > b)
                    return 1;
                return 0;
            }
        });
        
        for(int i = 0;i<a.length;i++)
            maxHeap.add(a[i]);
        
        for(int i = 0;i<a.length;i++)
            System.out.print(maxHeap.poll()+ " ");
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print( a[i] + " ");
        System.out.println("");
    }
}
