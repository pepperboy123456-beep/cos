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

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class BottomUpDPPractice {
    public static void main(String[] args) {
        BottomUpDPPractice obj = new BottomUpDPPractice();
        
        System.out.println(obj.numSquares(3));
    }
    
    public int numSquares(int n) {
        
        if(n < 0)
            return 0;
        
        if(n == 0)
            return 1;
        
        int[] dp = new int[n+1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        
        for(int i = 1;i<=n;i++)
        {
            if((int)Math.sqrt(i) == Math.sqrt(i))
                dp[i] = 1;
            else
            {
                for(int j = 1;j<i;j++)
                {
                    dp[i] = Math.min(dp[i], dp[j] + dp[i-j]);
                }
            }
        }
        
        return dp[n];
    }
}
