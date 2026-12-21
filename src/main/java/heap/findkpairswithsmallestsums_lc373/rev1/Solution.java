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
package heap.findkpairswithsmallestsums_lc373.rev1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
//        int[] a1 = {0 , 1, 10};
//        int[] a2 = {5, 8 , 30 ,100};
        int[] a1 = {1, 2, 4};
        int[] a2 = {5, 5};
        int k = 4;
                
        obj.print(obj.kSmallestPairs(a1, a2, k));
    }
    
    public List<int[]> kSmallestPairs(int[] a1, int[] a2, int k)
    {
        List<int[]> output = new ArrayList<>();
        
        if(a1.length == 0 || a2.length == 0 || k == 0)
            return output;
        
        PriorityQueue<Pair> minHeap = new PriorityQueue<>(k, new Comparator<Pair>(){
            @Override
            public int compare(Pair p1, Pair p2)
            {
                return (int)((long)(p1.n1 + p1.n2) - (long)(p2.n1 + p2.n2));
            }
        });
        
        // initial values added to minHeap, definitely the root of the min heap is the smallest element
        // since it's the minimum of both arrays
        for(int i = 0;i<a1.length;i++)
        {
            minHeap.add(new Pair(a1[i], a2[0], 0));
        }
        
        while(minHeap.size() > 0 && k > 0)
        {
            Pair pair = minHeap.poll();
            
            output.add(new int[]{pair.n1, pair.n2});
            
            if( (pair.indexInOtherDimension + 1)  < a2.length)
            {
                Pair newPairInContention = new Pair(pair.n1, a2[pair.indexInOtherDimension+1], pair.indexInOtherDimension+1);
                minHeap.add(newPairInContention);
            }
             
            k--;
        }
        
        return output;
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

class Pair
{
    int n1;
    int n2;
    int indexInOtherDimension;
    
    public Pair( int n1, int n2, int indexInOtherDimension ) {
        this.n1 = n1;
        this.n2 = n2;
        this.indexInOtherDimension = indexInOtherDimension;
    }
    
    public String toString()
    {
        return "[" + n1 + "," + n2 + "," + indexInOtherDimension + "," + "]";
    }
}
