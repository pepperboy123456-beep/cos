/*
 * SlidingWindowMaximum.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package slidingwindow.slidingwindowmaximum_lc239.rev1;

import java.util.Deque;
import java.util.LinkedList;

/**
 * @author aftabhassan
 *
 *https://leetcode.com/problems/sliding-window-maximum/
 */
public class Practice {

    /**
     * @param args
     */
    public static void main( String[] args ) {
        // TODO Auto-generated method stub
//        int[] a = {1,3,-1,-3,5,3,6,7};
//        int[] a = {0,1,2,3,4,5,7};
//        int k = 3;
        
        int[] a = {1, 3, 1, 2, 0, 5};
        int k = 3;
        
        Practice obj = new Practice();
        obj.print( obj.maxSlidingWindow( a, k ) );
    }

    public int[] maxSlidingWindow(int[] a, int k) {
        
        if(a == null || a.length == 0 || a.length < k)
            return new int[0];
        
        int[] output = new int[a.length-k+1];
        Deque<Integer> options = new LinkedList<>();
        
        for(int i = 0;i<a.length;i++)
        {
            // remove elements that are not in the current window
            while(options.size() > 0 && options.peek() +k <= i)
                options.removeFirst();
            
            // if current element is greater than any of the elements in current window, remove those elements
            // You have to remove from the end, because the elements are stored in descending order
            // so the element at the end has the highest chance of being thrown away
            // and your objective is to remove all those elements that are less than a[i]
            while(options.size() > 0 && a[options.getLast()]  <= a[i])
                options.removeLast();
            
            // CASES - Irrespective of whether current element is lesser or greater than the first of deque, insert it
            // CASE 1 : If current element is greater, 1 10 1000 100000 and k = 3, then you have got rid of the smaller
            // elements in the previous step, and so, go ahead, insert it
            // ------------------
            // CASE 2 : If lesser, 10 9 8 7 6 and k=3,
            // we still need to insert, because, it is possible that there may be a window in the
            // future [8 7 6], that does not have this large element[10], so this smaller element may be the 
            // possible answer because the ones to come are even smaller 
            options.addLast(i);
            
            // we poll, because one element could be the output more than once
            // 1 2 10 5 6 7 and k = 3
            // 10 is the output for the windows [1 2 10], [2 10 5], [10 5 6]
            if(i>=(k-1))
                output[i+1-k] = a[options.getFirst()]; 
        }
        
        return output;
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print( a[i] + " " );
    }
}
