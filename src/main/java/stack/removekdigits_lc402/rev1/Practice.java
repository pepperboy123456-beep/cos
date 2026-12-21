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
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
//        String num = "2340";
        String num = "1432219";
        int k = 3;
        System.out.println(obj.removeKdigits(num, k));
    }
    
    public String removeKdigits(String num, int k) {
        
        Stack<Character> stack = new Stack<>(); 
        
        if(num ==null || num.length() ==0 || k <= 0)
            return num;
                
        for(int i = 0;i<num.length();i++)
        {
            while(stack.size() > 0 && (stack.peek() > num.charAt(i)) && k > 0 )
            {
                stack.pop();
                k--;
            }
            
            stack.push(num.charAt(i));
        }        
        
        String output = "";
        // here the characters are stored in ascending order since,
        // in the pop step, we removed the bigger character if previous character was bigger than current 
        while(stack.size() > 0)
            output = stack.pop() + output;
        
        int low = 0;
        while(low < output.length() && output.charAt(low) == '0')
            low++;
        
        // if there is still more k, removal has to be done from the end, because, the characters
        // are sorted in ascending order in output
        int high = output.length()-1;
        high -= k;
        if(high-low+1 > 0)
            return output.substring(low, high+1);
         return "0";                
    }
}
