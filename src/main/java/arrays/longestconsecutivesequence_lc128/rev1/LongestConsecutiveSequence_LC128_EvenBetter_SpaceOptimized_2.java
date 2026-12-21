/*
 * LongestConsecutiveSequence_LC128_Linear.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.longestconsecutivesequence_lc128.rev1;

import java.util.HashSet;

/**
 * @author aftabhassan
 *
 *This works because an element can be part of ONLY ONE CLUSTER, so if you removed from any one cluster (visited)
 *, it doesn't have to be considered/thought of again
 */
public class LongestConsecutiveSequence_LC128_EvenBetter_SpaceOptimized_2 {
    public static void main( String[] args ) {
        LongestConsecutiveSequence_LC128_EvenBetter_SpaceOptimized_2 obj = new LongestConsecutiveSequence_LC128_EvenBetter_SpaceOptimized_2();
        
        int[] a = {6, 100, 4, 200, 1, 3, 2, 5, 7};
        System.out.println( obj.longestConsecutive( a ) );
    }
    
    public int longestConsecutive(int[] a) {
        
        if(a == null || a.length == 0)
            return 0;
        
        int maxCount = 0;
        
        HashSet<Integer> contents = new HashSet<>();
        for(int i = 0;i<a.length;i++)
            contents.add(a[i]);
        
        for(int i= 0;i<a.length;i++)
        {
            int count = 0;
            if(contents.remove(a[i]))
            {
                int current = a[i];
                count++;
                a[i]--;
                while(contents.remove(a[i]))
                {
                    count++;
                    a[i]--;
                }
                
                a[i] = current;
                a[i]++;
                while(contents.remove(a[i]))
                {
                    count++;
                    a[i]++;
                }
                
                maxCount = Math.max(maxCount, count);
            }
        }
        
        return maxCount;
    }
}
