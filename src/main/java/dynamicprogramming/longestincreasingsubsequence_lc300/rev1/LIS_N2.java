/*
 * LISN2.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.longestincreasingsubsequence_lc300.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class LIS_N2 {
    public static void main(String[] args) {
        int[] a = {1, 3, 4, -1, 5, 8, 2, 3, 12, 7, 9, 10};
        
        LIS_N2 obj = new LIS_N2();
        
        System.out.println(obj.lengthOfLIS(a));
    }
    
    public int lengthOfLIS( int[] a)
    {
        if(a == null || a.length == 0)
            return 0;
        
        int[] temp = new int[a.length];
        Arrays.fill(temp, 1);
        int max = 1;
        
        for(int i = 1;i<a.length;i++)
        {
            for(int j = 0;j<i;j++)
            {
                if(a[i] > a[j])
                {
                    temp[i] = Math.max(temp[i], temp[j]+1);
                    max = Math.max(max, temp[i]);
                }
            }
        }
        
        return max;
    }
    
    public void print(int[] a){
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
