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
public class Practice2 {
    public static void main(String[] args) {
        int[] a = {-1, 2, 1, -4};
        int target = 1;
        
//        int[] a = {0, 1, 2};
//        int target = 0;
        
//        int[] a = {0, 1, 1, 1};
//        int target = -100;
        
        Practice2 obj = new Practice2();
        
        System.out.println(obj.threeSumClosest(a, target));
    }
    
    public int threeSumClosest(int[] a, int target) {
        int output = 0;
        int diff = Integer.MAX_VALUE;

        Arrays.sort(a);
        for(int i = 0;i<a.length-2;i++)
        {
            int low = i+1;
            int high = a.length-1;
                         
            while(low < high)
            {
                int sum = a[i] + a[low] + a[high]; 
                if(diff == 0)
                    return sum;
                
                else
                {
                    if(Math.abs(target-sum) < diff)
                    {
                        output = sum;
                        diff = Math.abs(target-sum);
                    }
                    
                    if(sum > target)
                        high--;
                    else
                        low++;
                }
            }           
        }
        
        return output;
    }
}
