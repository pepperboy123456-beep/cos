/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.threesumsmaller_lc259;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        int[] a = {-2, 0, 1, 3};
        int target = 2;
        
        Solution obj = new Solution();
        System.out.println(obj.threeSumSmaller(a, target));
    }
    
    public int threeSumSmaller(int[] a, int target) {
        int output = 0;
        
        Arrays.sort(a);
        for(int i = 0;i<a.length;i++)
        {
            int low = i+1;
            int high = a.length-1;
            
            while(low < high)
            {
                int sum = a[i] + a[low] + a[high];
                
                if(sum < target)
                {
                    output += ((high-low+1)-1);
                    low++;
                }
                else
                {
                    high--;
                }                    
            }
        }
        
        return output;
    }
}
