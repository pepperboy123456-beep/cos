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
package dynamicprogramming.russiandollenvelopes_lc354.rev1;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 * http://www.programcreek.com/2014/04/leetcode-longest-increasing-subsequence-java/
 */
public class Practice {
    public static void main(String[] args) {
        int[][] envelopes = {{5,4},{6,4},{6,7},{2,3}};
        
        Practice obj = new Practice();
        
        System.out.println(obj.maxEnvelopes(envelopes));
    }
    
    public int maxEnvelopes(int[][] envelopes) {
        
        if(envelopes == null || envelopes.length == 0)
            return 0;
        
        Arrays.sort(envelopes, new Comparator<int[]>(){
            @Override
            public int compare(int[] a, int[] b)
            {
                if(a[0] < b[0])
                    return -1;
                else if(a[0] > b[0])
                    return 1;
                else
                {
                    if(a[1] > b[1])
                        return -1;
                    else if(a[1] < b[1])
                        return 1;
                    return 0;
                }
            }
        });
        
        int count = 0;
        int[] temp = new int[envelopes.length];
        Arrays.fill(temp, Integer.MAX_VALUE);
        for(int i = 0;i<envelopes.length;i++)
        {
            int index = Arrays.binarySearch(temp, envelopes[i][1]);
            if(index < 0)
                index = -(index+1);
            
            temp[index] = envelopes[i][1];
            count = Math.max(count, index+1);
        }
        return count;
    }
}
