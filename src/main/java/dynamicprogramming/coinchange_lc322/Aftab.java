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
package dynamicprogramming.coinchange_lc322;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        int[] coins = {1, 3, 5};
        int amount = 1;
        System.out.println(obj.coinChange(coins, amount));
    }
    
    public int coinChange(int[] coins, int amount) {
        
        if(coins==null || coins.length == 0 || amount <= 0)
            return 0;
        
        int[] dp = new int[amount+1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        
//        for(int i = 0;i<coins.length;i++)
//            dp[coins[i]] = 1;
        
        for(int i = 0;i<=amount;i++)
        {
            for(int j = 0;j<coins.length;j++)
            {
                dp[i] = Math.min(dp[i], (i-coins[j]>=0 && dp[i-coins[j]]!=Integer.MAX_VALUE)?dp[i-coins[j]]+1:dp[i]);
            }
        }
        
        return dp[amount]!=Integer.MAX_VALUE?dp[amount]:-1;
    }
}
