/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarysearch.heaters_lc475.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        int[] houses = {1,2,3,4};
        int[] heaters = {1,4};
        
        Practice obj = new Practice();
        
        System.out.println(obj.findRadius(houses, heaters));
    }
    
    public int findRadius(int[] houses, int[] heaters)
    {
        if(houses == null || heaters == null || houses.length == 0 || heaters.length == 0)
            return 0;
        
        Arrays.sort(heaters);
       
       int output = 0;
       
       // for every house, find the nearest heater
       for(int i = 0;i<houses.length;i++)
       {
           int heaterIndex = Arrays.binarySearch(heaters, houses[i]);

           // that means, there is a heater in the same position, so distance would be 0
           if(heaterIndex >= 0)
               continue;
           
           heaterIndex = -(heaterIndex+1);
           
           // this has to be re-initialized to Integer.MAX_VALUE for every house
           // otherwise, just because the first house is at a distance of 1 from the heater
           // all others are assumed to at distance 1
           int radius = Integer.MAX_VALUE;
           if(heaterIndex != heaters.length)
               radius = Math.min(radius, heaters[heaterIndex] - houses[i]);
           
           if(heaterIndex != 0)
               radius = Math.min(radius, Math.abs(heaters[heaterIndex-1] - houses[i]));
           
           output = Math.max(output, radius);
       }
       
       return output;
    }
}
