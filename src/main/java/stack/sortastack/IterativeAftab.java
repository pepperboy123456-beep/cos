/*
 * RecursiveCopied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package stack.sortastack;

import java.util.ListIterator;
import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class IterativeAftab {
    
    // Driver method 
    public static void main(String[] args) 
    {
        Stack<Integer> s = new Stack<>();
        int[] a = {30, -5, 18, 14, 3};
        for(int i = 0;i<a.length;i++)
            s.push(a[i]);
        
        IterativeAftab obj = new IterativeAftab();
      
        System.out.println("Stack elements before sorting: ");
        obj.printStack(s);
      
        obj.sortStack(s);
      
        System.out.println(" \n\nStack elements after sorting:");
        obj.printStack(s);
      
    }
    
    public void sortStack(Stack<Integer> stack)
    {
        if(stack.size() == 0)
            return;
        
        boolean sorted = false;
        Stack<Integer> tempStack = new Stack<Integer>();        
        while(true)
        {
            int top = stack.pop();
            while(stack.size() > 0 && top > stack.peek())
            {
                tempStack.push(top);
                top = stack.pop();
            }
            
            if(stack.size() > 0)
            {
                tempStack.push(top);
                top = stack.pop();
            }
            else
                sorted = true;
            
            while(tempStack.size() > 0 && top > tempStack.peek())
                stack.push(tempStack.pop());                
            stack.push(top);
            while(tempStack.size() > 0)
                stack.push(tempStack.pop());
            
            if(sorted)
                return;
        }                       
    }
    
    // Utility Method to print contents of stack
    public void printStack(Stack<Integer> s)
    {
       ListIterator<Integer> lt = s.listIterator();
        
       // forwarding
       while(lt.hasNext())
           lt.next();
        
       // printing from top to bottom
       while(lt.hasPrevious())
           System.out.print(lt.previous()+" ");
    }
}
