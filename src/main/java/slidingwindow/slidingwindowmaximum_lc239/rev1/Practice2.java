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
public class Practice2 {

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
        
        Practice2 obj = new Practice2();
        obj.print( obj.maxSlidingWindow( a, k ) );
    }

    public int[] maxSlidingWindow(int[] a, int k) {
        
        if(a == null || a.length == 0 || a.length < k)
            return new int[0];
        
        int[] output = new int[a.length-k+1];
        Deque<Integer> indices = new LinkedList<>();
        
        for(int i = 0;i<a.length;i++)
        {
            // This line ensures that the elements you're seeing now in deque, all belong to the same/current window
            while(indices.size() > 0 && indices.peekFirst() <= i-k)
                indices.pollFirst();
            
            while(indices.size() > 0 && a[indices.peekLast()] < a[i])
                indices.pollLast();
            
            indices.addLast(i);
            
            if(i >= (k-1))
                output[i-(k-1)] = a[indices.peekFirst()];
        }
        
        return output;
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print( a[i] + " " );
    }
}
