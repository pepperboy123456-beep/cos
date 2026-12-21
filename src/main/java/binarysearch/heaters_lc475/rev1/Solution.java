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
public class Solution {
    public static void main(String[] args) {
        int[] houses = {1};
        int[] heaters = {100};
        
        Solution obj = new Solution();
        
        System.out.println(obj.findRadius(houses, heaters));
    }
    
    public int findRadius(int[] houses, int[] heaters)
    {
        Arrays.sort(heaters);
        int output = 0;
        
        for(int i= 0;i<houses.length;i++)
        {
            int index = Arrays.binarySearch(heaters, houses[i]);
            if(index < 0)
            {
                index = -(index+1);
                
                int distToLeftHeater = index>0?(houses[i]-heaters[index-1]):Integer.MAX_VALUE;
                int distToRightHeater = index<heaters.length?(heaters[index]-houses[i]):Integer.MAX_VALUE;
                
                output = Math.max(output, Math.min(distToLeftHeater, distToRightHeater));
            }
        }
        
        return output;
    }
}
