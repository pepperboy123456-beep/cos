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
 *
 */
public class Copied {
    
    public static void main(String[] args) {
        
//        int[] a = {1, 2, 3, 4, 5};
//        int[] a = {5, 4, 3, 2, 1};
        int[] a = {10, 0, 6, 15, 8};
        
        Copied obj = new Copied();
        System.out.println(obj.calcDroneMinEnergy(a));
    }
    
    public int calcDroneMinEnergy(int[] a)
    {
        if(a == null || a.length<=1 )
            return 0;
        
        int largestEnergyDeficit = 0;
        int energyBalance = 0;
        
        for(int i = 1;i<a.length;i++)
        {
            energyBalance = energyBalance + (a[i-1] - a[i]);
            if (energyBalance < largestEnergyDeficit)
                largestEnergyDeficit = energyBalance;
        }
        
        return -1*(largestEnergyDeficit);
    }
    
}
