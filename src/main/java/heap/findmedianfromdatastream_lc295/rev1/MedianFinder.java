/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package heap.findmedianfromdatastream_lc295.rev1;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * @author aftabhassan
 *
 */
public class MedianFinder {
         
    PriorityQueue<Integer> rightHeap;
    PriorityQueue<Integer> leftHeap;
    
    public static void main(String[] args) {
        MedianFinder obj = new MedianFinder();
        
        int[] a = {5, 4, 1, 3, 2, 6, 8, 9, 7, 10};
        for(int i = 0;i<a.length;i++)
        {
            obj.addNum(a[i]);
            System.out.println(obj.findMedian());
        }
        
        System.out.println("done");
    }
    
    /** initialize your data structure here. */
    public MedianFinder() {
        leftHeap = new PriorityQueue<Integer>(new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b)
            {
                return b-a;
            }
        });
        
        rightHeap = new PriorityQueue<Integer>(new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b)
            {
                return a-b;
            }
        });                
    }
    
    public void addNum(int num) {
        
        /*
         * Remember : all the elements to the left of median are less than the median, with median being the highest
         *            among all those numbers, so max heap
         *            
         *            all the elements to the right of median are greater than the median, with median being the lowest
         *            among all those numbers, so min heap             
         *             
         *       Left  Right
         *       Max  Min
         *    / ----|----\
         *   /            \   
         *  /              \
         *  
         */
        
        // has to go to right side of median, which is the min heap 
        if( num > findMedian())
        {
            balanceHeapSystemAndInsert(rightHeap, leftHeap, num);
        }
        
        // has to go to left side of median, which is max heap
        else
        {
            balanceHeapSystemAndInsert(leftHeap, rightHeap, num);
        }
    }
    
    /*
     * heap1 : "heap where you want to insert"
     * heap2 : other heap
     */
    public void balanceHeapSystemAndInsert(PriorityQueue<Integer> heap1, PriorityQueue<Integer> heap2, int num)
    {
        // if addition of element does not break balance, just insert it
        if(heap1.size() <= heap2.size())
        {
            heap1.add(num);
        }
        
        // if addition of element does break balance, transfer the root from the "heap where you want to insert",
        // on to the other heap, so as to make place in the "heap where you want to insert"
        else
        {
            heap2.add(heap1.poll());
            heap1.add(num);
        }
    }
    
    public double findMedian() {
        if(rightHeap.size() == 0 && leftHeap.size() == 0)
            return 0;
        else if(rightHeap.size() == 0)
            return leftHeap.peek();
        else if(leftHeap.size() == 0)
            return rightHeap.peek();        
        else if(rightHeap.size() == leftHeap.size())
            return ((double)rightHeap.peek() + (double)leftHeap.peek())/2;
        else if(rightHeap.size() > leftHeap.size())
            return rightHeap.peek();
        else
            return leftHeap.peek();
    }
}
