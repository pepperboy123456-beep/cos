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
public class PracticeNotSpaceEfficientImplementation {
    
    Stack<Integer> minStack;

    /** initialize your data structure here. */
    public PracticeNotSpaceEfficientImplementation() {
        minStack = new Stack<>();
    }
    
    public static void main(String[] args) {
        PracticeNotSpaceEfficientImplementation obj = new PracticeNotSpaceEfficientImplementation();
        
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
        // This is needed because, what if you pop everything out, then minSoFar remains as the earlier one
        // Always get the min value so far from stack.peek, not from some class member variable called
        // minSoFar that you maintain        
        int minSoFar = minStack.size()>0?minStack.peek():Integer.MAX_VALUE;//at the moment
        minSoFar = Math.min(minSoFar, x);//upon processing the new element x
        minStack.push(x);
        minStack.push(minSoFar);
    }

    public void pop() {
        minStack.pop();
        minStack.pop();
    }
    
    public int top() {       
        int min = minStack.pop();
        int topVal = minStack.peek();
        minStack.push(min);
        return topVal;
    }
    
    public int getMin() {
        return minStack.peek();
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
