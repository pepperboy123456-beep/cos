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
public class RecursiveGFG {
    
    // Driver method 
    public static void main(String[] args) 
    {
        Stack<Integer> s = new Stack<>();
        int[] a = {30, -5, 18, 14, 3};
        for(int i = 0;i<a.length;i++)
            s.push(a[i]);

        RecursiveGFG obj = new RecursiveGFG();
      
        System.out.println("Stack elements before sorting: ");
        obj.printStack(s);
      
        obj.sortStack(s);
      
        System.out.println(" \n\nStack elements after sorting:");
        obj.printStack(s);
      
    }
    
    // Method to sort stack
    public void sortStack(Stack<Integer> s)
    {
        // If stack is not empty
        if (!s.isEmpty())
        {
            // Remove the top item
            int x = s.pop();
      
            // Sort remaining stack
            sortStack(s);
      
            // Push the top item back in sorted stack
            sortedInsert(s, x);
        }
    }
    
    // Recursive Method to insert an item x in sorted way
    public void sortedInsert(Stack<Integer> s, int x)
    {
        // Base case: Either stack is empty or newly inserted
        // item is greater than top (more than all existing)
        if (s.isEmpty() || x > s.peek())
        {
            s.push(x);
            return;
        }
      
        // If top is greater, remove the top item and recur
        int temp = s.pop();
        sortedInsert(s, x);
      
        // Put back the top item removed earlier
        s.push(temp);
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
