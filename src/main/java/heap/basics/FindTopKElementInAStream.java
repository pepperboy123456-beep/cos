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

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * @author aftabhassan
 *
 */
public class FindTopKElementInAStream {
    
    int[] a = new int[10];
    
    public static void main(String[] args) {
        FindTopKElementInAStream obj = new FindTopKElementInAStream();
        
        for(int i = 0;i<obj.a.length;i++)
        {
            obj.a[i] = (int)(Math.random()*100);
        }
        
        obj.print(obj.a);
        int[] b = new int[obj.a.length];
        for(int i = 0;i<obj.a.length;i++)
            b[i] = obj.a[i];
        Arrays.sort(obj.a);
        obj.print(obj.a);
        obj.print(obj.findTopKElements(b, 5));
    }
    
    public int[] findTopKElements( int[] a, int k )
    {
        PriorityQueue<Integer> minHeap = new PriorityQueue<Integer>(k, new Comparator<Integer>(){
            @Override
            public int compare( Integer a, Integer b )
            {
                return a-b;
            }
        });
        
        for(int i = 0;i<k;i++)
            minHeap.add(a[i]);
        
        for(int i = k;i<a.length;i++)
        {
            if(a[i] > minHeap.peek())
            {
                minHeap.poll();
                minHeap.add(a[i]);
            }
        }
        
        int[] output = new int[k];
        int i = 0;
        while(minHeap.size() > 0)
        {
            output[i++] = minHeap.poll();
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
