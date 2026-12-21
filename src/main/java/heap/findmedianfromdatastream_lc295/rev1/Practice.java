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
public class Practice {
         
    PriorityQueue<Integer> leftMaxHeap;
    PriorityQueue<Integer> rightMinHeap;
    
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        int[] a = {5, 4, 1, 3, 2, 6, 8, 9, 7, 10};
        for(int i = 0;i<a.length;i++)
        {
            obj.addNum(a[i]);
//            System.out.println(obj.findMedian());
        }
        
        System.out.println("done");
    }
    
    /** initialize your data structure here. */
    public Practice() {
        leftMaxHeap = new PriorityQueue<Integer>(new Comparator<Integer>(){
            @Override
            public int compare(Integer a, Integer b)
            {
                if(a < b)
                    return 1;
                else if(a > b)
                    return -1;
                return 0;
            }
        });
        
        rightMinHeap = new PriorityQueue<Integer>(new Comparator<Integer>(){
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
    }
    
    public void addNum(int num) {
       double median = findMedian();
       
       // should go to leftMaxHeap
       if(num <= median)
       {
           insertIntoOneOfTheHeapsAndKeepSystemBalanced(num, leftMaxHeap, rightMinHeap);
       }
       
       // should go to rightMinHeap
       else
       {
           insertIntoOneOfTheHeapsAndKeepSystemBalanced(num, rightMinHeap, leftMaxHeap);
       }
    }
    
    public void insertIntoOneOfTheHeapsAndKeepSystemBalanced(int num, PriorityQueue<Integer> heap1, PriorityQueue<Integer> heap2)
    {
        if(heap1.size() > heap2.size())
            heap2.add(heap1.poll());
        
        heap1.add(num);        
    }
    
    public double findMedian()
    {
        if(leftMaxHeap.size() > rightMinHeap.size())
            return leftMaxHeap.peek();
        
        else if(rightMinHeap.size() > leftMaxHeap.size())
            return rightMinHeap.peek();
        
        else
        {
            if(leftMaxHeap.size() == 0)//basically both 0
                return 0;
            return (double)(leftMaxHeap.peek() + rightMinHeap.peek())/2; 
        }            
    }
}
