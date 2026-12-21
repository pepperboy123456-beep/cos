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
public class Copied {
    public static void main(String[] args) {
        Copied obj = new Copied();
        
        /*
         * [0,0,0,0,0,2,2,2,2]
[-3,22,35,56,76]
22
         */
        int[] a1 = {1, 100, 101};
        int[] a2 = {2, 4, 6, 8};
        int k = 100;
                
        obj.print(obj.kSmallestPairs(a1, a2, k));
    }
    
    class Pair{
        int[] pair;
        int idx; // current index to nums2
        long sum;
        Pair(int idx, int n1, int n2){
            this.idx = idx;
            pair = new int[]{n1, n2};
            sum = (long) n1 + (long) n2;
        }
        
        @Override
        public String toString()
        {
            return "idx:"+idx+",["+pair[0]+","+pair[1]+"]"+",sum=="+sum;
        }
    }
    class CompPair implements Comparator<Pair> {
        public int compare(Pair p1, Pair p2){
            return Long.compare(p1.sum, p2.sum);
        }
    }
    public List<int[]> kSmallestPairs(int[] nums1, int[] nums2, int k)
    {
        List<int[]> ret = new ArrayList<>();
        if (nums1==null || nums2==null || nums1.length ==0 || nums2.length ==0) return ret;
        int len1 = nums1.length, len2=nums2.length;  

        PriorityQueue<Pair> q = new PriorityQueue(k, new CompPair()); 
        for (int i=0; i<nums1.length && i<k ; i++)
        { // only need first k number in nums1 to start  
            q.offer( new Pair(0, nums1[i],nums2[0]) );
        }
        for (int i=1; i<=k && !q.isEmpty(); i++)
        { // get the first k sums
            Pair p = q.poll(); 
            ret.add( p.pair );
            if (p.idx < len2 -1 )
            { // get to next value in nums2
                int next = p.idx+1;
                q.offer( new Pair(next, p.pair[0], nums2[next]) );
            }
        }
        return ret;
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
