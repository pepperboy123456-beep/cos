/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package slidingwindow.slidingwindowmedian_lc480.rev1;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    
    PriorityQueue<Integer> minHeap = new PriorityQueue<Integer>();
    PriorityQueue<Integer> maxHeap = new PriorityQueue<Integer>(
        new Comparator<Integer>()
        {
            public int compare(Integer i1, Integer i2)
            {
                return i2.compareTo(i1);
            }
        }
    );
    
    public static void main(String[] args)
    {
        Solution obj = new Solution();
        int[] a = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        
        double[] output = new double[a.length - k + 1];
        output = obj.medianSlidingWindow(a, k);
        for(int i = 0;i<output.length;i++)
            System.out.print(output[i] + " ");
    }
    
    public double[] medianSlidingWindow(int[] nums, int k)
    {
        int n = nums.length - k + 1;
        if (n <= 0)
            return new double[0];
        double[] result = new double[n];
        
        for (int i = 0; i <= nums.length; i++)
        {
            if (i >= k)
            {
                result[i - k] = getMedian();
                remove(nums[i - k]);
            }
            
            if (i < nums.length)
            {
                add(nums[i]);
            }
        }
        
        return result;
    }
    
    private void add(int num)
    {
        if (num < getMedian())
        {
            maxHeap.add(num);
        }
        else
        {
            minHeap.add(num);
        }
        if (maxHeap.size() > minHeap.size())
        {
                minHeap.add(maxHeap.poll());
        }
        if (minHeap.size() - maxHeap.size() > 1)
        {
            maxHeap.add(minHeap.poll());
        }
    }
    
    private void remove(int num)
    {
        if (num < getMedian())
        {
            maxHeap.remove(num);
        }
        else
        {
            minHeap.remove(num);
        }
        if (maxHeap.size() > minHeap.size())
        {
                minHeap.add(maxHeap.poll());
        }
        if (minHeap.size() - maxHeap.size() > 1)
        {
            maxHeap.add(minHeap.poll());
        }
    }
    
    private double getMedian()
    {
        if (maxHeap.isEmpty() && minHeap.isEmpty())
            return 0;
            
        if (maxHeap.size() == minHeap.size())
        {
            return ((double)maxHeap.peek() + (double)minHeap.peek()) / 2.0;
        }
        else
        {
                return (double)minHeap.peek();
        }
    }
}
