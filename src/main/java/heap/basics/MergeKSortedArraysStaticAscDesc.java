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
public class MergeKSortedArraysStaticAscDesc {
    public static void main(String[] args) {
        
//        int[][] a = { {1,4,6}, {2,3,8}, {9,10,12} };
        int[][] a = { {6,4,1,},{3,2,1},{9,1,0} };
        
        print(mergearrays(a));
    }
    
    static class Element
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

    
    public static int[] mergearrays(int[][] a) {
        
        if(a == null || a.length == 0)
            return null;
       
        int[] output = new int[a.length*a[0].length];
        
        PriorityQueue<Element> heap = null;
        if(a[0].length>1 && a[0][0]<a[0][1])
        {
            heap = new PriorityQueue<Element>(a.length, new Comparator<Element>(){
                @Override
                public int compare(Element a, Element b)
                {
                    return a.val-b.val;
                }
             });
        }
        else
        {
            heap = new PriorityQueue<Element>(a.length, new Comparator<Element>(){
                @Override
                public int compare(Element a, Element b)
                {
                    return b.val-a.val;
                }
             });
        }
       
        for(int i = 0;i<a.length;i++)
        {
            heap.add(new Element(a[i][0], i, 0));
        }
        
        int i = 0;
        while(heap.size() > 0)
        {
            Element root = heap.poll();
            output[i++] = root.val;
            
            if(a[root.sourceArray].length != root.indexInSourceArray+1)
                heap.add(new Element(a[root.sourceArray][root.indexInSourceArray+1], root.sourceArray, root.indexInSourceArray+1));
        }
                
        return output;
    }
    
    public static void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print( a[i] + " ");
        System.out.println("");
    }
}
