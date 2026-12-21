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
public class PracticeIterativeGFG {
    
    // Driver method 
    public static void main(String[] args) 
    {
        Stack<Integer> s = new Stack<>();
        
        int[] a = {10, 1, 4, 6, 7, 3, 2, 8, 5, 9};
        for(int i = 0;i<a.length;i++)
            s.push(a[i]);

        PracticeIterativeGFG obj = new PracticeIterativeGFG();
      
        System.out.println("Stack elements before sorting: ");
        obj.printStack(s);
      
        Stack<Integer> output = obj.sortStack(s);
      
        System.out.println(" \n\nStack elements after sorting:");
        obj.printStack(output);
      
    }
    
    // http://www.geeksforgeeks.org/sort-stack-using-temporary-stack/
    public Stack<Integer> sortStack(Stack<Integer> input)
    {
        Stack<Integer> output = new Stack<Integer>();
                
        while(input.size() > 0 )
        {
            int top = input.pop();
            while(output.size() > 0 && output.peek() > top)
                input.push(output.pop());
            output.push(top);
        }
        
        return output;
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
