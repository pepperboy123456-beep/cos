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
public class Iterative {
    public static void main(String[] args) {
        Iterative obj = new Iterative();
        
        System.out.println(obj.climbStairs(4));
    }
    
    public int climbStairs(int n) {
        
        if(n <= 0)
            return 0;
        
        int[] dp = new int[n+1];
        
        dp[0] = 1;
        dp[1] = 1;
        
        for(int i = 2;i<=n;i++)
        {
            dp[i] = dp[i-1] + dp[i-2];
        }
        
        return dp[n];
    }
}
