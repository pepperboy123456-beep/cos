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
public class Practice {
    public static void main(String[] args) {
        
    }
    
    public List<int[]> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<int[]> output = new ArrayList<>();
        
        if(nums1.length == 0 || nums2.length == 0)
            return output;
        
        PriorityQueue<PairP> minHeap = new PriorityQueue<PairP>(k, new Comparator<PairP>(){
            @Override
            public int compare(PairP pair1, PairP pair2)
            {
                if(pair1.n1+pair1.n2 < pair2.n1+pair2.n2)
                    return -1;
                return 1;
            }
        });
        
        for(int i = 0;i<nums1.length;i++)
            minHeap.add(new PairP(nums1[i], nums2[0], 0));
        
        while(minHeap.size() > 0 && k>0)
        {
            PairP confirmedOutput = minHeap.poll();
            
            if(confirmedOutput.indexInSecondArray < nums2.length-1)
                minHeap.add(new PairP(confirmedOutput.n1, nums2[(confirmedOutput.indexInSecondArray)+1], confirmedOutput.indexInSecondArray+1));
        
            output.add(new int[]{confirmedOutput.n1, confirmedOutput.n2});
            k--;
        }
        
        return output;
    }        
}

class PairP
{
    int n1;
    int n2;
    int indexInSecondArray;
    
    public PairP( int n1, int n2, int indexInSecondArray ) {
        this.n1 = n1;
        this.n2 = n2;
        this.indexInSecondArray = indexInSecondArray;
    }
}
