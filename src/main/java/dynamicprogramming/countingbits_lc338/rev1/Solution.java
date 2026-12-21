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
package dynamicprogramming.countingbits_lc338.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        int[] output = obj.countBits(5);
        for(int i = 0;i<output.length;i++)
            System.out.print(output[i] + " ");
    }
    
    public int[] countBits(int num) {
        int[] dp = new int[num+1];
        
        dp[0] = 0;
        for(int i = 1;i<=num;i++)
            dp[i] = dp[i>>1] + (i&1);
        
        return dp;
    }
}
