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
package stack.implementqueueusingstacks_lc232.rev1;

import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class PracticeSolutionOneStack {
    
    Stack<Integer> myStack;

    /** Initialize your data structure here. */
    public PracticeSolutionOneStack() {
        myStack = new Stack<>();
    }
    
    /** Push element x to the back of queue. */
    public void push(int x) {
        myStack.push(x);
    }
    
    /** Removes the element from in front of queue and returns that element. */
    public int pop() {
        if(myStack.size() == 1)
            return myStack.pop();
        
        int val = myStack.pop();
        int head = pop();
        myStack.push(val);
        
        return head;
    }
    
    /** Get the front element. */
    public int peek() {
        if(myStack.size() == 1)
            return myStack.peek();
        
        int val = myStack.pop();
        int head = peek();
        myStack.push(val);
        
        return head;
    }
    
    /** Returns whether the queue is empty. */
    public boolean empty() {
        return myStack.size() == 0;
    }
}
