/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.perfectsquares_lc279.rev1;

/**
 * @author aftabhassan
 *
 */
public class MostOptimalDP {
    public static void main(String[] args) {
        MostOptimalDP obj = new MostOptimalDP();
        
        System.out.println(obj.numSquares(11));
    }
    
    public int numSquares(int n) {
        
        int[] dp = new int[n+1];
        
        dp[0] = 0;//think, for a perf. square, it will be 0 + that number + 1 (remember: we're always adding +1)
        for(int i = 1;i<=n;i++)
        {
            int j = 1;
            int min = Integer.MAX_VALUE;
            while(i - (j*j) >= 0)
            {
                min = Math.min(min, dp[i-(j*j)]+1);// the +1 is because, j is the number we're adding to th sum                
                j++;
            }
            dp[i] = min;
        }
        
        return dp[n];
    }
   
}
