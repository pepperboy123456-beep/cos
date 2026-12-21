/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package stack.basiccalculator_lc224;

import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        System.out.println(obj.calculate("-1+(4+5)+(6-8)"));
    }
    
    public int calculate(String s) {
        int result = 0;//includes removing from stack, and appending to current frame
        int number = 0;//only current frame
        int sign = 1;
        Stack<Integer> myStack = new Stack<>();
        
        for(int i = 0;i<s.length();i++)
        {
            char c = s.charAt(i);
            
            if(c == '+')
            {
                result += (sign*number);
                sign = 1;
                number = 0;
            }
            else if(c == '-')
            {
                result += (sign*number);
                sign = -1;
                number = 0;
            }
            else if(c == '(')
            {
                myStack.push(result);
                myStack.push(sign);
                sign = 1;
                result = 0;
            }
            else if(c == ')')
            {
                result += (sign*number);
                number = 0;
                result *= myStack.pop();
                result += myStack.pop();
            }
            else if(Character.isDigit(c))
            {
                number = number*10 + (c-'0');
            }
        }
        
        if(number != 0) result += sign * number;
        return result;
    }
}
