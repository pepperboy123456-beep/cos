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

import java.util.Deque;
import java.util.LinkedList;

/**
 * @author aftabhassan
 *
 */
public class TusharRoy {
    
    public static void main(String[] args) {
        int[] a = {2, 1, 2, 3, 1};
        
        TusharRoy obj = new TusharRoy();
        System.out.println(obj.largestRectangleArea(a));
    }
    
    public int largestRectangleArea(int[] input) {
     
        Deque<Integer> stack = new LinkedList<Integer>();
        int maxArea = 0;
        int area = 0;
        int i;
        for(i=0; i < input.length;)
        {
            if(stack.isEmpty() || input[stack.peekFirst()] <= input[i])
            {
                stack.offerFirst(i++);
            }
            else
            {
                int top = stack.pollFirst();
                //if stack is empty means everything till i has to be
                //greater or equal to input[top] so get area by
                //input[top] * i;
                if(stack.isEmpty())
                {
                    area = input[top] * i;
                }
                //if stack is not empty then everythin from i-1 to input.peek() + 1
                //has to be greater or equal to input[top]
                //so area = input[top]*(i - stack.peek() - 1);
                else
                {
                    area = input[top] * (i - stack.peekFirst() - 1);
                }
                if(area > maxArea)
                {
                    maxArea = area;
                }
            }
        }
        
        while(!stack.isEmpty())
        {
            int top = stack.pollFirst();
            //if stack is empty means everything till i has to be
            //greater or equal to input[top] so get area by
            //input[top] * i;
            if(stack.isEmpty())
            {
                area = input[top] * i;
            }
            //if stack is not empty then everything from i-1 to input.peek() + 1
            //has to be greater or equal to input[top]
            //so area = input[top]*(i - stack.peek() - 1);
            else
            {
                area = input[top] * (i - stack.peekFirst() - 1);
            }
            
            if(area > maxArea)
            {
                maxArea = area;
            }
        }
        return maxArea;
    }
}
