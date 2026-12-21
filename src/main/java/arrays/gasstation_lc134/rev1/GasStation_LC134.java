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
 */
public class GasStation_LC134 {
    public static void main( String[] args ) {
        int[] cost = {};
        int[] gas = {};
        
        GasStation_LC134 obj = new GasStation_LC134();
        System.out.println( obj.canCompleteCircuit( gas, cost ) );
    }
    
    public int canCompleteCircuit(int[] gas, int[] cost)
    {
        for(int i = 0;i<gas.length;i++)
        {
            if(canTravelAroundCircuit( i, gas, cost ) == true)
                return i;
        }
        return -1;
    }
    
    /* Only adjacent moves allowed */
    public boolean canTravelAroundCircuit( int i, int[] gas, int[] cost )
    {
        int currentFuelInTank = 0;
        int visited = 0;
        
        while( visited < gas.length )
        {
            if(currentFuelInTank + gas[i] - cost[i] >= 0)
            {
                currentFuelInTank += gas[i] - cost[i];
                i = (i+1)%gas.length;
                visited++;
            }
            
            else
                return false;
        }
        
        return true;
    }
}
