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
public class Aftab {
    public static void main(String[] args) {
        int[] a = {-1, 2, 1, -4};
        int target = 1;
        
        Aftab obj = new Aftab();
        
        System.out.println(obj.threeSumClosest(a, target));
    }
    
    public int threeSumClosest(int[] a, int target) {
        Integer min = null;// instead of this, and if(min == null... ) check, you could initialize min to a[0]+a[1]+a[2], or a[0]+a[1]+a[a.length-1] or anything, really
        Arrays.sort(a);
        
        for(int i = 0;i<a.length;i++)
        {
            int sum = a[i];
            
            int low = i + 1;
            int high = a.length-1;
            
            while(low < high)
            {
                sum = a[i] + a[low] + a[high];
                if(min == null || Math.abs(sum-target) < Math.abs(min-target))
                    min = sum;
                
                if(sum == target)
                    return target;
                else if(sum < target)
                    low++;
                else
                    high--;
            }
        }
        
        return min;
    }
}
