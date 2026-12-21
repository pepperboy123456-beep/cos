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
public class Solution {
    public static void main(String[] args) {
        int[][] envelopes = {{5,4},{6,4},{6,7},{2,3}};
        
        Solution obj = new Solution();
        
        System.out.println(obj.maxEnvelopes(envelopes));
    }
    
    public int maxEnvelopes(int[][] envelopes) {
        
        if(envelopes == null || envelopes.length==0)
            return 0;
        
        // sort by asc first dimension; if first dimensions of two arrays are equal, sort by desc second dim
        Arrays.sort(envelopes, new Comparator<int[]>(){
            @Override
            public int compare(int[] a, int[] b)
            {
                if(a[0] != b[0])
                {
                    return a[0]-b[0];
                }
                else
                {
                    //[3, 4] cannot contain [3, 3], so we need to put [3, 4] before [3, 3] when sorting otherwise it will be counted as an increasing number if the order is [3, 3], [3, 4]
                    return b[1]-a[1];
                }
            }
        });
                
        // N2 method
//        int[] temp =new int[envelopes.length];
//        int max = 1;
//        Arrays.fill(temp, 1);
//        for(int i = 1;i<envelopes.length;i++)
//        {
//            for(int j = 0;j<i;j++)
//            {
//                if(envelopes[i][1] > envelopes[j][1])
//                {
//                    temp[i] = Math.max(temp[i], temp[j]+1);
//                    max = Math.max(max, temp[i]);
//                }
//            }
//        }
        
        // N log n method
        int[] temp = new int[envelopes.length];
        int len = 0;
        for(int i = 0;i<envelopes.length;i++)
        {
            int index = Arrays.binarySearch(temp, 0, len, envelopes[i][1]);
            if(index < 0)
                index = -(index+1);
            if(index == len)
                len++;
            temp[index] = envelopes[i][1];
        }
        
        return len;
    }
}
