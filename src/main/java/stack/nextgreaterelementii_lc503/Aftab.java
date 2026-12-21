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
package stack.nextgreaterelementii_lc503;

import java.util.Arrays;
import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
//        int[] a = {1, 4, 8, 2, 5, 3, 6, 9, 7};
        int[] a = {1, 2, 1};
        
        Aftab obj = new Aftab();
        
        obj.print(obj.nextGreaterElements(a));
    }
    
    public int[] nextGreaterElements(int[] nums1) {
        
        int[] output = new int[nums1.length*2];
        Stack<Integer> stack = new Stack<>();
        
        int[] nums = new int[nums1.length*2];
        for(int i = 0;i<nums1.length;i++)
        {
            nums[i] = nums1[i];
            nums[i+nums1.length] = nums1[i];
        }
            
        int i = nums.length-1;
        while(i >= 0)
        {
            while(stack.size() > 0 && stack.peek() <= nums[i])
                stack.pop();
            
            if(stack.size() > 0)
                output[i] = stack.peek();
            else
                output[i] = -1;
            
            stack.push(nums[i]);
            if(nums[i] > nums[nums.length-1])
                output[nums.length-1] = nums[i];
            
            i--;
        }
        
        return Arrays.copyOfRange(output, 0, nums1.length);
        
    }
    
    public void print( int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
