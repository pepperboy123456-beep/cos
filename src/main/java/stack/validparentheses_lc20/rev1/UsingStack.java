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
package stack.validparentheses_lc20.rev1;

import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class UsingStack {
    public static void main(String[] args) {
        
        UsingStack obj = new UsingStack();
        System.out.println(obj.isValid("({})[{}()]"));
    }
    
    public boolean isValid(String s) {
        
        Stack<Character> myStack = new Stack<>();
        for(int i = 0;i<s.length();i++)
        {
            if(s.charAt(i) == '(')
                myStack.push(')');
            
            if(s.charAt(i) == '[')
                myStack.push(']');
            
            if(s.charAt(i) == '{')
                myStack.push('}');
            
            else if(s.charAt(i) == ')' || s.charAt(i) == ']' || s.charAt(i) == '}')
            {
                if(myStack.size() == 0)
                    return false;
                
                char ch = myStack.pop();       
                if( ch != s.charAt(i))
                    return false;
            }
        }
        
        return myStack.size() == 0;
    }
}
