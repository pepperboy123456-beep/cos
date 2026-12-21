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
package math.sorttransformedarray_lc360;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        int[] x = {-4, -2, 2, 4};
        int a = 1, b = 3, c = 5;
        
        Solution obj = new Solution();
        obj.print(obj.sortTransformedArray(x, a, b, c));
        
        a = -1; b = 3; c = 5;
        obj.print(obj.sortTransformedArray(x, a, b, c));
    }
    
    public int[] sortTransformedArray(int[] nums, int a, int b, int c) {
        int[] output = new int[nums.length];
        int start = 0;
        int end = nums.length-1;
        int index = (a>=0)?(nums.length-1):0;
        
        while(start<=end)
        {
            int startNum = compute(nums[start], a, b, c);
            int endNum = compute(nums[end], a, b, c);
            
            //start filling from the end
            if(a>=0)
            {
                if(startNum >= endNum)
                {
                    output[index--] = startNum;
                    start++;
                }
                else
                {
                    output[index--] = endNum;
                    end--;
                }   
            }
            
            //start filling from the start
            else
            {
                if(startNum <= endNum)
                {
                    output[index++] = startNum;
                    start++;
                }
                else
                {
                    output[index++] = endNum;
                    end--;
                }
            }
        }
        
        return output;
    }
    public int compute(int x, int a, int b, int c) {
        return a * x * x + b * x + c;
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
