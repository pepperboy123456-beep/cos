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

import java.util.HashSet;

/**
 * @author aftabhassan
 * This one, initially I thought the question was such that,
 * you can choose which place you want to go to next,
 * and that's why the n! solution
 */
public class Aftab {
    
    public static void main(String[] args) {
        
        int[] a = {10, 0, 6, 15, 8};
        
        Aftab obj = new Aftab();
        System.out.println(obj.calcDroneMinEnergy(a));
    }
    
    public int calcDroneMinEnergy(int[] a)
    {
        HashSet<Integer> visited = new HashSet<>();
        visited.add(0);
        
//        return calcDroneMinEnergy(a, visited, 0, 0)-1;
        return calcDroneMinEnergy(a, visited, 0, 0);
    }
    
    public int calcDroneMinEnergy(int[] a, HashSet<Integer> visited, int currentHeightIndex, int fuel)
    {
        if(visited.size() == a.length)
            return 0;
        
        int minProvide = Integer.MAX_VALUE;
        int provide = 0;
        for(int i = 0;i<a.length;i++)
        {
            if(!visited.contains(i))
            {
                visited.add(i);
                
                // needs more fuel
//                if(fuel + (a[currentHeightIndex]-a[i]) <= 0)
                if(fuel + (a[currentHeightIndex]-a[i]) < 0)
//                    provide = 1 + (fuel + a[currentHeightIndex]-a[i])*-1 + calcDroneMinEnergy(a, visited, i, 1);
                    provide = 0 + (fuel + a[currentHeightIndex]-a[i])*-1 + calcDroneMinEnergy(a, visited, i, 0);
                else
                    provide = 0 + calcDroneMinEnergy(a, visited, i, fuel + (a[currentHeightIndex]-a[i]));
                minProvide = Math.min(minProvide, provide);
                visited.remove(i);
            }
        }
        return minProvide;
    }
}
