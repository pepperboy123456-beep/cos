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
public class Practice2 {
    
    public static void main( String[] args ) {
        Practice2 obj = new Practice2();
        
//        System.out.println( obj.decodeString( "3[a2[4[c]4[d]]]" ) );
//        System.out.println( obj.decodeString( "4[c]4[d]4[e]" ) );
//        System.out.println( obj.decodeString( "4[c4[d]]4[e]" ) );
//        System.out.println( obj.decodeString( "3[cd]ef" ) );
        System.out.println( obj.decodeString( "ab2[cd3[e]]" ) );//abcdeeecdeee
    }
       
    public String decodeString(String s) {
        String currentString = "";
        int currentNum = 0;
        Stack<Integer> integerStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();
        
        for(int i = 0;i<s.length();i++)
        {
            if(s.charAt(i) >= 'a' && s.charAt(i) <= 'z')
            {
                currentString += s.charAt(i);
            }
            else if(s.charAt(i) >= '0' && s.charAt(i) <= '9')
            {
                currentNum = currentNum*10 + s.charAt(i)-'0';
            }
            else if(s.charAt(i) == '[')
            {
                stringStack.push(currentString);
                integerStack.push(currentNum);
                currentString = "";
                currentNum = 0;
            }
            else //if(s.charAt(i) == ']')
            {
                String prevString = stringStack.pop();
                int prevNum = integerStack.pop();
                
                String temp = currentString;
                for(int j = 0;j<prevNum-1;j++)
                    currentString += temp;
                currentString = prevString + currentString;
            }
        }
        
        return currentString;
    }
}
