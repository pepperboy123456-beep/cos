/*
 * Recursive.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.climbingstairs_lc70.rev2;

/**
 * @author aftabhassan
 *
 */
public class IterativePractice2 {
    public static void main(String[] args) {
        IterativePractice2 obj = new IterativePractice2();
        
        System.out.println(obj.climbStairs(10));
    }
    
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
        dp[1] = 1;
        dp[2] = 2;
        /*
         * This could be replaced with
         * dp[0] = 1;
           dp[1] = 1;
           But for me, the initialization dp[0] = 1 makes no sense
         */
        
        for(int i = 3;i<=n;i++)
        {
            dp[i] = dp[i-1] + dp[i-2];
        }
        
        return dp[n];
    }
}
