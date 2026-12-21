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
package stack.decodestring_lc394.rev2;

import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    
    public static void main( String[] args ) {
        Practice obj = new Practice();
        
//        System.out.println( obj.decodeString( "3[a2[4[c]4[d]]]" ) );
//        System.out.println( obj.decodeString( "4[c]4[d]4[e]" ) );
//        System.out.println( obj.decodeString( "4[c4[d]]4[e]" ) );
//        System.out.println( obj.decodeString( "3[cd]ef" ) );
        System.out.println( obj.decodeString( "ab2[cd3[e]]" ) );
    }
    
    /*
     *  *Basic idea:
         *If you encounter a [, then everything until then has to pushed into a stack, and that has to be processed
         *first. And the part inside the bracket has to be processed first. 
         *
         *When you encounter a ], expand, and add to expand
         *
         *The expand at the last step, is the output.
     */
    public String decodeString(String s) {
        String expand = "";
        int num = 0;
        Stack<Integer> integerStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();
        
        for(int i = 0;i<s.length();i++)
        {
            char c = s.charAt(i);
            
            if(c >= 'a' && c <= 'z')
            {
                expand += c;
            }
            
            else if(c >= '0' && c <= '9')
            {
                num = num*10 + Integer.valueOf(c-'0'); 
            }
            
            else if(c == '[')
            {
                integerStack.push(num);
                stringStack.push(expand);
                expand = "";//reset
                num = 0;//reset
            }
            
            else if(c == ']')
            {
                int repetition = integerStack.pop();
                String temp = expand;
                for(int j = 0;j<repetition-1;j++)//because expand already is 1 count 
                    expand += temp;
                if(stringStack.size() > 0)
                    expand = stringStack.pop() + expand;
            }
        }
        
        return expand;
    }
}