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
package arrays.droneflightplanner.rev1;

/**
 * @author aftabhassan
 * This one, initially I thought the question was such that,
 * you can choose which place you want to go to next,
 * and that's why the n! solution
 */
public class Practice {
    
    public static void main(String[] args) {
        
        int[] a = {10, 0, 6, 15, 8};
        
        Practice obj = new Practice();
        System.out.println(obj.calcDroneMinEnergy(a));
    }
    
    public int calcDroneMinEnergy(int[] a)
    {
        if(a == null || a.length == 0)
            return 0;
        
        int output = 0;
        int cumulative = 0;
        for(int i=1;i<a.length;i++)
        {
            cumulative += (a[i-1]-a[i]);
            if(cumulative < 0)
            {
                output += Math.abs(cumulative);
                cumulative = 0;
            }
        }
        
        return output;
    }
}
