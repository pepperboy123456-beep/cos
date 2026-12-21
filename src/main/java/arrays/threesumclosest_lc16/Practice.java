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
package arrays.threesumclosest_lc16;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
//        int[] a = {-1, 2, 1, -4};
//        int target = 1;
        
        int[] a = {0, 1, 2};
        int target = 0;
        
//        int[] a = {0, 1, 1, 1};
//        int target = -100;
        
        Practice obj = new Practice();
        
        System.out.println(obj.threeSumClosest(a, target));
    }
    
    public int threeSumClosest(int[] a, int target) {
        int closest = 0;
        
        Arrays.sort(a);
        int originalTarget = target;
        int minDiff = Integer.MAX_VALUE;
        for(int i = 0;i<a.length-2;i++)
        {
            target = originalTarget-a[i];
            
            int low = i+1;
            int high = a.length-1;
            while(low < high)
            {
                if(Math.abs(target -(a[low]+a[high])) < minDiff)
                {
                    minDiff = Math.abs(target -(a[low]+a[high]));
                    closest = a[i] + a[low] + a[high];
                }
                
                if(a[low] + a[high] == target)
                    return closest;
                
                else if(a[low] + a[high] < target)
                    low++;
                
                else
                    high--;
            }
        }
        return closest;
    }
}
