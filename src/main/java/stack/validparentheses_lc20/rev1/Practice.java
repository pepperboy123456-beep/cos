/*
 * Practice.java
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

import java.util.Hashtable;
import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        
    }
    
    public boolean isValid(String str) {
        
        Hashtable<Character, Character> pairs = new Hashtable<>();
        pairs.put(')', '(');
        pairs.put('}', '{');
        pairs.put(']', '[');
        
        Stack<Character> myStack = new Stack<>();
        
        for(int i = 0;i<str.length();i++)
        {
            char c = str.charAt(i);
            if(!pairs.containsKey(c))
                myStack.push(c);
            else
            {
                if(myStack.size() == 0)
                    return false;
                Character top = myStack.pop();
                if(top != pairs.get(c))
                    return false;
            }
        }
        
        return myStack.size() == 0;
    }
}
