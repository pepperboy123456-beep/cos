/*
 * NearestSmallerNumberOnLeftSideInArray_GFG.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.countofsmallernumbersafterself_lc315.rev1;

import java.util.Stack;

/**
 * @author aftabhassan
 * http://www.geeksforgeeks.org/find-the-nearest-smaller-numbers-on-left-side-in-an-array/
 */
public class NearestSmallerNumberOnLeftSideInArray_GFG {
    public static void main(String[] args) {
        int[] a = {1, 3, 2, 31, 78, 99, 12, 0, 21, 43, 1, 1, 5, 7, 4};
        
        NearestSmallerNumberOnLeftSideInArray_GFG obj = new NearestSmallerNumberOnLeftSideInArray_GFG();
        
        obj.print(obj.printPrevSmaller(a));
    }
    
    public int[] printPrevSmaller(int[] a)
    {
        int[] output = new int[a.length];
        
        Stack<Integer> myStack = new Stack<>();
        for(int i = 0;i<a.length;i++)
        {
            while(myStack.size() > 0 && myStack.peek() >= a[i])
                myStack.pop();
            
            output[i] = myStack.size() == 0?-1:myStack.peek();
            myStack.push(a[i]);
        }
        
        return output;
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
