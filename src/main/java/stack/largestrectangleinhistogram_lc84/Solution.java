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
package stack.largestrectangleinhistogram_lc84;

import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    
    public static void main(String[] args) {
        int[] a = {2, 1, 2, 3, 1};
        
        Solution obj = new Solution();
        System.out.println(obj.largestRectangleArea(a));
    }
    
    public int largestRectangleArea(int[] heights) {
     
        Stack<Integer> toDo = new Stack<>();
        int maxArea = 0;
        
        for(int i = 0;i<heights.length;i++)
        {
            if(heights[i] >= toDo.peek())
            {
                toDo.push(i);
            }
            else
            {
                int poppedIndex = toDo.pop();
                
                while(toDo.size() > 0)
                {
                    if(heights[toDo.peek()] > heights[i])
                    {
                        int area = heights[poppedIndex] * (i - 1 - toDo.peek());
                        maxArea = Math.max(maxArea, area);
                    }
                    else
                        break;
                }
                
                int area = heights[poppedIndex] * i;
                maxArea = Math.max(maxArea, area);
                
                toDo.push(i);
            }
        }
        
        return maxArea;
    }
}
