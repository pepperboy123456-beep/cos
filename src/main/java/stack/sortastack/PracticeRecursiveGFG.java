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
public class PracticeRecursiveGFG {
    
    // Driver method 
    public static void main(String[] args) 
    {
        Stack<Integer> s = new Stack<>();
        
//        int[] a = {1, 4, 3, 2, 5};
        int[] a = {10, 1, 4, 6, 7, 3, 2, 8, 5, 9};
        for(int i = 0;i<a.length;i++)
            s.push(a[i]);

        PracticeRecursiveGFG obj = new PracticeRecursiveGFG();
      
        System.out.println("Stack elements before sorting: ");
        obj.printStack(s);
      
        obj.sortStack(s);
      
        System.out.println(" \n\nStack elements after sorting:");
        obj.printStack(s);
      
    }
    
    // http://www.geeksforgeeks.org/sort-stack-using-temporary-stack/
    public void sortStack(Stack<Integer> input)
    {
        if(input.size() == 0)
            return;
        
        int top = input.pop();
        sortStack(input);
        maintainSortedOrderWithNewElement(input, top);
    }
    public void maintainSortedOrderWithNewElement(Stack<Integer> input, int val)
    {
        if(input.size() == 0 || val > input.peek())
            input.push(val);
        else
        {
            int top = input.pop();
            maintainSortedOrderWithNewElement(input, val);
            input.push(top);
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
