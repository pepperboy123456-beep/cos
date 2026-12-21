/*
 * PracticeNaive.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package heap.findkpairswithsmallestsums_lc373.rev1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * @author aftabhassan
 *
 */
public class PracticeNaive {
    public static void main(String[] args) {
        
    }
    
public List<int[]> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        
        List<int[]> output = new ArrayList<>();
        if(!isValid(nums1) || !isValid(nums2) || k <= 0)
            return output;
        
        PriorityQueue<int[]> minHeap = new PriorityQueue<int[]>(k, new Comparator<int[]>(){
            @Override
            public int compare(int[] a, int[] b)
            {
                return (a[0]+a[1] - (b[0]+b[1]));
            }
        });
        
        for(int i = 0;i<nums1.length;i++)
        {
            for(int j = 0;j<nums2.length;j++)
            {
                minHeap.add(new int[]{nums1[i], nums2[j]});
            }
        }
        
        while(minHeap.size() > 0 && k > 0)
        {
            output.add(minHeap.poll());
            k--;
        }
        return output;
    }
    
    public boolean isValid(int[] a)
    {
        if(a == null || a.length == 0)
            return false;
        return true;
    }
}
