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
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main( String[] args ) {
        Practice obj = new Practice();
        
        int[] a = {6, 100, 4, 200, 1, 3, 2, 5, 7};
        System.out.println( obj.longestConsecutive( a ) );
    }
    
    public int longestConsecutive(int[] a) {
        
        if(a == null || a.length == 0)
            return 0;
        
        Set<Integer> mySet = new HashSet<>();
        for(int i = 0;i<a.length;i++)
        {
            mySet.add(a[i]);
        }
        
        int count = 1;
        int max = count;
        for(int i = 0;i<a.length;i++)
        {
            int search = a[i]-1;
            count = 1;
            while(mySet.contains(search))
            {
                count++;
                mySet.remove(search);
                --search;
            }
            
            search = a[i]+1;
            while(mySet.contains(search))
            {
                count++;
                mySet.remove(search);
                ++search;
            }
            
            max = Math.max(max, count);
        }
        
        return max;
    }
}
