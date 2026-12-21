/*
 * GasStation_LC134.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.gasstation_lc134.rev1;

/**
 * @author aftabhassan
 *
 */
/*
 * https://leetcode.com/problems/gas-station/
 * Based on : https://discuss.leetcode.com/topic/25289/straightforward-java-linear-solution-with-o-1-space-explanation-and-math-proof
 * 
 */
public class GasStation_LC134_Optimized {
    public static void main( String[] args ) {
        int[] gas = {30, 20, 10, 20, 40, 20};
        int[] cost = {20, 40, 10, 5, 20, 15};
        
        GasStation_LC134_Optimized obj = new GasStation_LC134_Optimized();
        System.out.println( obj.canCompleteCircuit( gas, cost ) );
    }
    
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int cumulative = 0;
        for(int i = 0;i<gas.length;i++)
        {
            cumulative += gas[i] - cost[i];
        }
        
        /* solution does not exist - confirmed */
        if(cumulative < 0)
            return -1;
        
        /* solution definitely exists */
        cumulative = 0;
        int start = 0;
        for(int i = 0;i<gas.length;i++)
        {
            cumulative += gas[i] - cost[i];
            if(cumulative < 0)
            {
                start = i+1;
                cumulative = 0;
            }
        }
        return start;
    }
}
