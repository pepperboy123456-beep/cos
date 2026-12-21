/*
 * OneByOne.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package stack.removekdigits_lc402.rev1;

import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class Practice2 {
    public static void main(String[] args) {
        Practice2 obj = new Practice2();
        
        String num = "2340";
//        String num = "10";
        int k = 2;
        System.out.println(obj.removeKdigits(num, k));
    }
    
    public String removeKdigits(String num, int k) {
        Stack<Character> stack = new Stack<>();
        String output = "";
        
        for(int i = 0;i<num.length();i++)
        {
            while(stack.size() > 0 && stack.peek()>num.charAt(i) && k>0)
            {
                stack.pop();
                k--;
            }
            stack.push(num.charAt(i));
        }
        
        while(stack.size() > 0)
            output = stack.pop() + output;
        
        int low = 0;
        // remove from the front
        while(low<output.length() && output.charAt(low) == '0')
            low++;
        // remove from the back, since it's sorted from the front
        int high = output.length()-1;
        while(k > 0)
        {
            high--;
            k--;
        }
        if(low > high)
            return "0";
        return output.substring(low, high+1);
//        return output.substring(low, output.length());
    }
}
