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
public class Aftab_PQ_But_WrongEvictionAndReplacementLogic_DoesNotWork {
    public static void main(String[] args) {
        Aftab_PQ_But_WrongEvictionAndReplacementLogic_DoesNotWork obj = new Aftab_PQ_But_WrongEvictionAndReplacementLogic_DoesNotWork();
        
        int[] a1 = {0,1};
        int[] a2 = {-3,35,56,76};
        int k = 100;
                
        obj.print(obj.kSmallestPairs(a1, a2, k));
    }
    
    public List<int[]> kSmallestPairs(int[] a1, int[] a2, int k)
    {
        List<int[]> output = new ArrayList<>();
        
        if(a1.length == 0 || a2.length == 0 || k == 0)
            return output;
        
        PriorityQueue<PPair> minHeap = new PriorityQueue<>(k, new Comparator<PPair>(){
            @Override
            public int compare(PPair p1, PPair p2)
            {
                return (int)((long)(p1.n1 + p1.n2) - (long)(p2.n1 + p2.n2));
            }
        });
        
        //initial values added to minHeap, definitely the root of the min heap is the smallest element
        //since it's the minimum of both arrays
        for(int i = 0;i<a1.length;i++)
        {
            minHeap.add(new PPair(a1[i], a2[0]));
        }
        
        //one by one polling, and adding another one into contention
//        k = Math.min(k, a1.length*a2.length);
        int ia1 = 0, ia2 = 0;
        while(minHeap.size() > 0 && k > 0)
        {
            PPair pair = minHeap.poll();
            k--;
            int[] o = {pair.n1, pair.n2};
            output.add( o );
            System.out.println("Adding [" + pair.n1 + "," + pair.n2 + "]");
            
            ia2++;
            if(ia2 == a2.length)
            {
                ia1++;
                ia2 = 1;
            }
            
            if(ia1 < a1.length)
                minHeap.add(new PPair(a1[ia1], a2[ia2]));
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

class PPair
{
    int n1;
    int n2;
    
    public PPair( int n1, int n2 ) {
        this.n1 = n1;
        this.n2 = n2;
    }
    
    public String toString()
    {
        return "[" + n1 + "," + n2 + "]";
    }
}
