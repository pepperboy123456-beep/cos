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
public class Practice3 {
    public static void main(String[] args) {
        
        Practice3 obj = new Practice3();
    
        int[] a1 = {1, 7, 11};
        int[] a2 = {2, 4, 6};
        int k = 3;
              
       obj.print(obj.kSmallestPairs(a1, a2, k));
    }
    
    public List<int[]> kSmallestPairs(int[] nums1, int[] nums2, int k) {
                
        List<int[]> output = new ArrayList<>();
        
        if(nums1.length == 0 || nums2.length == 0)
            return output;
                
        PriorityQueue<Data> minHeap = new PriorityQueue<Data>(k, new Comparator<Data>(){
            @Override
            public int compare(Data d1, Data d2)
            {
                if( (d1.sum < d2.sum) )
                    return -1;
                else if( (d1.sum > d2.sum) )
                    return 1;
                return 0;
            }
        }); 
        for(int i = 0;i<nums1.length;i++)
            minHeap.add(new Data(i, 0, nums1[i]+nums2[0]));
        
        while(minHeap.size() > 0 && k > 0)
        {
            Data data = minHeap.poll();
            output.add(new int[]{nums1[data.i], nums2[data.j]});
            
            if(data.j + 1 < nums2.length)
                minHeap.add(new Data(data.i, data.j+1, nums1[data.i]+nums2[data.j+1]));
            
            k--;
        }
        
        return output;
    }
    
    class Data
    {
        int i;
        int j;
        int sum;
        
        public Data(int i, int j, int sum) {
            this.i = i;
            this.j = j;
            this.sum = sum;
        }
        
        @Override
        public String toString()
        {
            return "["+"("+i+","+j+")"+":"+sum+"]";
        }
    }
    
    public void print(List<int[]> list)
    {
        for(int i = 0;i<list.size();i++)
        {
            for(int j = 0;j<list.get(i).length;j++)
                System.out.print(list.get(i)[j] + " ");
            System.out.println("");
        }
    }
}
