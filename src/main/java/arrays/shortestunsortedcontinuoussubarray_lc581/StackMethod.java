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
package arrays.shortestunsortedcontinuoussubarray_lc581;

import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class StackMethod {
    
    
    public static void main(String[] args) {
//        int[] a = {1, 2, 4, 7, 10, 11, 7, 12, 6, 7, 16, 18, 19};
//        int[] a = {1, 2, 3, 6, 5, 7, 4, 8, 9, 10};
        int[] a = {2, 6, 4, 8, 10, 9, 15};
//        int[] a = {Integer.MAX_VALUE, 1, 2, 3, 4, 5, 6, 7, 8, Integer.MIN_VALUE};
        
        StackMethod obj = new StackMethod();
        System.out.println(obj.findUnsortedSubarray(a));
    }
    
    public int findUnsortedSubarray(int[] a)
    {
        Stack<Integer> stack = new Stack<>();
        int low = a.length-1;
        for(int i = 0;i<a.length;i++)
        {
            while(!stack.isEmpty() && a[stack.peek()]>a[i])
            {
                low = Math.min(low, stack.pop());    
            }
            
            stack.push(i);
        }
        
        int high = 0;
        stack.clear();
        for(int i = a.length-1;i>=0;i--)
        {
            while(!stack.isEmpty() && a[stack.peek()]<a[i])
            {
                high = Math.max(high, stack.pop());    
            }
            
            stack.push(i);
        }
      
        if(low == a.length-1 && high == 0)
            return 0;
        return high-low+1;
    }
    
}
