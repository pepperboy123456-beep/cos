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

import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};
        int[] output = obj.dailyTemperatures(temperatures);
        
        for(int i = 0;i<output.length;i++)
            System.out.print(output[i] + " ");
    }
    
    public int[] dailyTemperatures(int[] temperatures) {
        if(temperatures == null || temperatures.length == 0)
            return new int[]{};
        
        Stack<Integer> toDo = new Stack<>();
        int[] output = new int[temperatures.length];
                
        for(int i = temperatures.length-1;i>=0;i--)
        {
            while(toDo.size() > 0 && temperatures[toDo.peek()] <= temperatures[i])
            {
                toDo.pop();
            }
            if(toDo.isEmpty())
                output[i] = 0;
            else
                output[i] = toDo.peek()-i;
            
            toDo.push(i);
        }
        
        return output;
    }
    
    // Aftab : Here I am starting from the second last index. More intuitive, but not necessary
//    public int[] dailyTemperatures(int[] temperatures) {
//        if(temperatures == null || temperatures.length == 0)
//            return new int[]{};
//        
//        Stack<Integer> toDo = new Stack<>();
//        int[] output = new int[temperatures.length];
//        output[temperatures.length-1] = 0;
//        toDo.push(temperatures.length-1);
//        
//        toDo.add(temperatures.length-1);
//        for(int i = temperatures.length-2;i>=0;i--)
//        {
//            while(toDo.size() > 0 && temperatures[toDo.peek()] <= temperatures[i])
//            {
//                toDo.pop();
//            }
//            if(toDo.isEmpty())
//                output[i] = 0;
//            else
//                output[i] = toDo.peek()-i;
//            
//            toDo.push(i);
//        }
//        
//        return output;
//    }
}
