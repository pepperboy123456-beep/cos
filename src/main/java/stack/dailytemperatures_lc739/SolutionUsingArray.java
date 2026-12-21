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
package stack.dailytemperatures_lc739;

/**
 * @author aftabhassan
 *
 */
public class SolutionUsingArray {
    public static void main(String[] args) {
        SolutionUsingArray obj = new SolutionUsingArray();
        
        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};
        int[] output = obj.dailyTemperatures(temperatures);
        
        for(int i = 0;i<output.length;i++)
            System.out.print(output[i] + " ");
    }
    
    public int[] dailyTemperatures(int[] temperatures)
    {
        if(temperatures == null || temperatures.length == 0)
            return new int[]{};
                
        int[] output = new int[temperatures.length];
        output[temperatures.length-1] = 0;
        int[] stack = new int[temperatures.length];
        int top = temperatures.length;
        
        for(int i = temperatures.length-1;i>=0;i--)
        {
            while(top < temperatures.length && temperatures[i] >= temperatures[stack[top]])
                top++;
            if(top < temperatures.length)
                output[i] = stack[top]-i;
            else
                output[i] = 0;
            stack[--top] = i;
        }
        
        return output;
    }
    
    /*
     * Though implement stack using array, is usually done with top=-1,
     * here, since you're traversing the array from the end, the top has to be at the end, top = temperatures.length
     */
}
