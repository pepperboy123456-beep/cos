/*
 * SlidingWindowMaximumCopied.java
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
 */
public class Copied {
    public static void main( String[] args ) {
//        int[] a = {9, 6, 11, 8, 10, 5, 4, 13, 93, 14};
        int[] a = {10, 5, 3, 8, 7, 12};
        
        Copied obj = new Copied();
        int[] result = obj.maxSlidingWindow( a, 4 );
        obj.print( result );
    }
    
    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }
         
        Deque<Integer> deque = new LinkedList<Integer>();
        int[] result = new int[nums.length - k + 1];
         
        for (int i = 0; i < nums.length; i++) {
            
            /* removing elements from the rear */
            while (!deque.isEmpty() && nums[i] >= nums[deque.getLast()]) {
                deque.removeLast();
            }
             
            /* adding element at the rear */
            deque.addLast(i);
             
            /* Remove if the element does not feature in the current window */ 
            if (i - deque.getFirst() + 1 > k) {
                deque.removeFirst();
            }
             
            /* Add to result */
            if (i + 1 >= k) {
                result[i + 1 - k] = nums[deque.getFirst()];
            }
        }
         
        return result;
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print( a[i] + " " );
    }
}
