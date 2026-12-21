/*
 * Copied2.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package stack.minstack_lc155.rev1;

import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    
    int min = Integer.MAX_VALUE;
    Stack<Integer> stack = new Stack<Integer>();
    
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        obj.push(4);
        obj.push(2);
        obj.push(3);
        obj.push(0);
        obj.push(1);
        
//        /* Testing getMin() */
//        while(obj.stack.size() > 0)
//        {
//            System.out.println(obj.getMin());
//            obj.pop();
//        }
        
//        /* Testing pop */
//        while(obj.stack.size() > 0)
//        {
//            System.out.println(obj.pop());
//        }
        
//        /* Testing top() */
//        while(obj.stack.size() > 0)
//        {
//            System.out.println(obj.top());
//            obj.pop();
//        }
        
        System.out.println(obj.getMin());
        System.out.println(obj.pop());
        System.out.println(obj.top());
        
    }
    
    public void push(int x) {
        // only push the old minimum value when the current 
        // minimum value changes after pushing the new value x
        if(x <= min){          
            stack.push(min);
            min=x;
        }
        stack.push(x);
    }

    public int pop() {
        // if pop operation could result in the changing of the current minimum value, 
        // pop twice and change the current minimum value to the last minimum value.
        int val = stack.pop();
        
        if( val == min)
            min=stack.pop();
        
        return val;
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return min;
    }
}
