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
public class Copied {
    public static void main(String[] args) {
//        int[] a = {1, 4, 8, 2, 5, 3, 6, 9, 7};
//        int[] a = {1, 2, 1};
        int[] a = {1, 2, 3};
        
        Copied obj = new Copied();
        
        obj.print(obj.nextGreaterElements(a));
    }
    
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length, next[] = new int[n];
        Arrays.fill(next, -1);
        Stack<Integer> stack = new Stack<>(); // index stack
        for (int i = 0; i < n * 2; i++) {
            int num = nums[i % n]; 
            while (!stack.isEmpty() && nums[stack.peek()] < num)
                next[stack.pop()] = num;
            if (i < n) stack.push(i);
        }   
        return next;
    }
    
    public void print( int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
