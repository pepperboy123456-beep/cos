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
package stack.minstack_lc155.rev1;

import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class PracticeYesSpaceEfficientImplementation {
    
    Stack<Integer> minStack;
    int min = Integer.MAX_VALUE;

    /** initialize your data structure here. */
    public PracticeYesSpaceEfficientImplementation() {
        minStack = new Stack<>();
    }
    
    public static void main(String[] args) {
        PracticeYesSpaceEfficientImplementation obj = new PracticeYesSpaceEfficientImplementation();
        
//        ["MinStack","push","push","push","getMin","pop","top","getMin"]
//                [[],[-2],[0],[-3],[],[],[],[]]
        
        obj.push(-2);
        obj.push(0);
        obj.push(-3);
        
        System.out.println(obj.getMin());
        obj.pop();
        System.out.println(obj.top());
        System.out.println(obj.getMin());
                
//        obj.push(2147483646);
//        obj.push(2147483646);
//        obj.push(2147483647);
//        
//        System.out.println(obj.top());
//        obj.pop();
//        
//        System.out.println(obj.getMin());
//        obj.pop();
//        
//        System.out.println(obj.getMin());
//        obj.pop();
//        
//        obj.push(2147483647);
//        System.out.println(obj.top());
//        
//        System.out.println(obj.getMin());
//        obj.push(-2147483648);
//        System.out.println(obj.top());
//        
//        System.out.println(obj.getMin());
//        obj.pop();
//        System.out.println(obj.getMin());
        
    }
            
    public void push(int x) {
        if(x <= min)
        {
            minStack.push(min);
            min = x;
        }
        minStack.push(x);//the element is always at the top, not the min
    }

    public void pop() {
        int val = minStack.pop();
        if(val == min)
            min = minStack.pop(); // Aftab : Remember : It's pop, because don't have to keep min in the stack
                                  // unless the min changes. So basically, only the second smallest element
                                  // is kept in stack
        // return val; // leetcode changed the method signature
    }
    
    public int top() {       
        return minStack.peek();
    }
    
    public int getMin() {
        return min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(x);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
