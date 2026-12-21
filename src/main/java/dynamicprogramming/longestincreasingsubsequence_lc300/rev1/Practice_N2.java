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

/**
 * @author aftabhassan
 *
 */
public class Practice_N2 {
    public static void main(String[] args) {
        int[] a = {1, 3, 4, -1, 5, 8, 2, 3, 12, 7, 9, 10};
        
        Practice_N2 obj = new Practice_N2();
        
        System.out.println(obj.lengthOfLIS(a));
    }
    
    public int lengthOfLIS( int[] a)
    {
        if(a == null || a.length == 0)
            return 0;
        
        int[] dp = new int[a.length];
        int max = 0;
        int output = 0;
        for(int i = 0;i<a.length;i++)
        {
            max = 0;
            for(int j = i-1;j>=0;j--)
            {
                if(a[j] < a[i])
                {
                    max = Math.max(max, dp[j]);
                }                    
            }
            dp[i] = max+1;
            output = Math.max(output, dp[i]);
        }
        
        return output;
    }
    
    public void print(int[] a){
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
