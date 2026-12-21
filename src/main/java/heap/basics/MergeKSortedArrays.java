/*
 * MergeKSortedArrays.java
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
public class MergeKSortedArrays {
    public static void main(String[] args) {
        MergeKSortedArrays obj = new MergeKSortedArrays();
        
        int[][] a = { {1,4,6}, {2,3,8}, {9,10,12} };
        
        obj.print(obj.mergearrays(a));
    }
    
    public int[] mergearrays(int[][] a) {
        int[] output = new int[a.length*a[0].length];

        PriorityQueue<Element> minHeap = new PriorityQueue<Element>(a.length, new Comparator<Element>(){
            @Override
            public int compare(Element a, Element b)
            {
                return a.val-b.val;
            }
         });
        
        int longestArrayIndex = 0;
        for(int i = 0;i<a.length;i++)
        {
            minHeap.add(new Element(a[i][0], i, 0));
            longestArrayIndex = (a[i].length>a[longestArrayIndex].length)?i:longestArrayIndex;
        }
        
        int i = 0;
        while(minHeap.size() > 0)
        {
            Element root = minHeap.poll();
            output[i++] = root.val;
            
            if(a[root.sourceArray].length != root.indexInSourceArray+1)
                minHeap.add(new Element(a[root.sourceArray][root.indexInSourceArray+1], root.sourceArray, root.indexInSourceArray+1));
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

class Element
{
    int val;
    int sourceArray;
    int indexInSourceArray;
    
    public Element( int val, int sourceArray, int indexInSourceArray ) {
        this.val = val;
        this.sourceArray = sourceArray;
        this.indexInSourceArray = indexInSourceArray;
    }
    
    @Override
    public String toString()
    {
        return String.format("(%s,%s,%s)", val, sourceArray, indexInSourceArray);
    }
}
