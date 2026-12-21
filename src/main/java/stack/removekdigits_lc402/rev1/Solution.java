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
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
//        String num = "2340";
        String num = "1002";
        int k = 3;
        System.out.println(obj.removeKdigits(num, k));
    }
    
    public String removeKdigits(String num, int k) {
        
        if(num ==null || num.length() ==0 ||k <= 0)
            return num;
        
        int allowedDigits = num.length() - k;
        
        Stack<Character> stack = new Stack<>();
        
        for(int i = 0;i<num.length();i++)
        {
            char c = num.charAt(i);
            
            while( (stack.size() > 0) && (c < stack.peek()) && (k > 0) )
            {
                stack.pop();
                k--;
            }                
            
            stack.push(c);
        }
        
        // now we have to reverse the stack
        String output = "";
        while(stack.size() > 0)
            output = stack.pop() + output;
        
        // removing the leading 0s
        int i = 0;
//        while(i<output.length() && output.charAt(i) == '0')
        while(i<allowedDigits && output.charAt(i) == '0')
            i++;
        
        // for the empty string case, return 0;
        // else return output
        return (i==allowedDigits)?"0":output.substring(i, allowedDigits);        
    }
}
