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
public class Practice2 {
    public static void main(String[] args) {
        
    }
    
    public List<int[]> kSmallestPairs(int[] nums1, int[] nums2, int k) {
                
        List<int[]> output = new ArrayList<>();
        
        if(nums1.length == 0 || nums2.length == 0)
            return output;
                
        PriorityQueue<Data> minHeap = new PriorityQueue<Data>(k, new Comparator<Data>(){
            @Override
            public int compare(Data d1, Data d2)
            {
                if( (d1.val1 + d1.val2) < (d2.val1 + d2.val2) )
                    return -1;
                else if( (d1.val1 + d1.val2) > (d2.val1 + d2.val2) )
                    return 1;
                return 0;       
            }
        }); 
        for(int i = 0;i<nums1.length;i++)
            minHeap.add(new Data(nums1[i],nums2[0], 0));
        
        while(minHeap.size() > 0 && k > 0)
        {
            Data data = minHeap.poll();
            output.add(new int[]{data.val1, data.val2});
            
            if(data.indexInOtherArray+1 < nums2.length)
                minHeap.add(new Data(data.val1, nums2[data.indexInOtherArray+1], data.indexInOtherArray+1));
            
            k--;
        }
        
        return output;
    }
    
    class Data
    {
        int val1;
        int val2;
        int indexInOtherArray;
        
        public Data(int val1, int val2, int indexInOtherArray) {
            this.val1 = val1;
            this.val2 = val2;
            this.indexInOtherArray = indexInOtherArray;
        }
    }
}
