/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.mincostclimbingstairs_lc746;

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        int[] cost = {1, 100, 1, 1, 1, 100, 1, 1, 100, 1};
//        int[] cost = {10, 15, 20};
        
        System.out.println(obj.minCostClimbingStairs(cost));
    }
    
    public int minCostClimbingStairs(int[] cost) {
        Hashtable<Integer, Integer> dp = new Hashtable<>();
        return Math.min(minCostClimbingStairs(cost, 0, dp),  minCostClimbingStairs(cost, 1, dp));
    }
    public int minCostClimbingStairs(int[] cost, int i, Hashtable<Integer, Integer> dp) {
        
        if(dp.containsKey(i))
            return dp.get(i);
        
        if(i == cost.length)
            return 0;
        
        if(i > cost.length)
            return -1;
        
        int one = minCostClimbingStairs(cost, i+1, dp);
        int two = minCostClimbingStairs(cost, i+2, dp);
        
        int output = -1;
        if(one == -1 && two == -1)
            output = -1;
        else if(one == -1)
            output = two + cost[i];
        else if(two == -1)
            output = one + cost[i];
        else output = Math.min(one, two) + cost[i];
        
        dp.put(i, output);
        return dp.get(i);
    }
}
