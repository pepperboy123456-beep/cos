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
public class IterativeGFG {
    
    // Driver method 
    public static void main(String[] args) 
    {
        Stack<Integer> s = new Stack<>();
        
        int[] a = {30, -5, 18, 14, 3};
        for(int i = 0;i<a.length;i++)
            s.push(a[i]);

        IterativeGFG obj = new IterativeGFG();
      
        System.out.println("Stack elements before sorting: ");
        obj.printStack(s);
      
        Stack<Integer> output = obj.sortStack(s);
      
        System.out.println(" \n\nStack elements after sorting:");
        obj.printStack(output);
      
    }
    
    // http://www.geeksforgeeks.org/sort-stack-using-temporary-stack/
    public Stack<Integer> sortStack(Stack<Integer> input)
    {
        Stack<Integer> tempStack = new Stack<>();
        
        while (input.size() > 0)
        {
           int top = input.pop();
           
           while(tempStack.size() > 0 && tempStack.peek()>top)
               input.push(tempStack.pop());
           
           tempStack.push(top);
        }
     
        return tempStack;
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
