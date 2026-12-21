/*
 * TopK.java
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
public class TopK {
    public static void main(String[] args) {
        int[] a = {};
        
        TopK obj = new TopK();
        obj.print(obj.topK(a, 3));
        
    }
    
    public int[] topK(int[] a, int k) {
        
        if(a.length == 0 || a== null)
            return new int[0];
        
        int limit = Math.min(k, a.length);
        int[] output = new int[limit];

        PriorityQueue<Integer> minHeap = new PriorityQueue<Integer>(limit, new Comparator<Integer>(){
           @Override
           public int compare(Integer a, Integer b)
           {
               return a-b;
           }
        });
        
        for(int i = 0;i<a.length;i++)
        {
            if(i<limit)
                minHeap.add(a[i]);
            
            else 
            {
                if(a[i] > minHeap.peek())
                {
                    minHeap.poll();
                    minHeap.add(a[i]);
                }
            }
        }
        
        int i = 0;
        while(minHeap.size() > 0)
        {
            output[--limit] = minHeap.poll();
        }
        
        return output;
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print( a[i] + " ");
        System.out.println("");
    }
}   
