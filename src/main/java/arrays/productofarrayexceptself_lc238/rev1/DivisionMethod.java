/*
 * DivisionMethod.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.productofarrayexceptself_lc238.rev1;

/**
 * @author aftabhassan
 *
 */
public class DivisionMethod {
    public static void main(String[] args) {
        DivisionMethod obj = new DivisionMethod();
        
        int[] a = {1, 0};
        int[] output = obj.productExceptSelf(a);
        
        obj.print(output);
    }
    
    public int[] productExceptSelf(int[] nums) {
        
        int zeroCount = 0;
        
        if(nums == null || nums.length == 0)
            return new int[0];
        
        int[] output = new int[nums.length];        
        long total = 1;
        for(int i = 0;i<nums.length;i++)
        {
            if(nums[i] == 0)
            {
                zeroCount++;
            }                
            else
            {
                total *= nums[i];
            }
        }
        
        for(int i = 0;i<nums.length;i++)
        {
            if(nums[i] == 0)
            {
                if(zeroCount >= 2)
                    output[i] = 0;
                else
                    output[i] = (int)total;
            }                
            else
            {
                if(zeroCount >= 1)
                    output[i] = 0;
                else
                    output[i] = (int)total/nums[i];
            }
        }
        return output;
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
    }
}
