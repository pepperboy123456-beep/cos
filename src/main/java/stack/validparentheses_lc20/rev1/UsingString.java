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

/**
 * @author aftabhassan
 *
 */
public class UsingString {
    public static void main(String[] args) {
        
        UsingString obj = new UsingString();
        System.out.println(obj.isValid("(({})[{}()]"));
    }
    
    public boolean isValid(String s) {
        
        String temp = "";
        for(int i = 0;i<s.length();i++)
        {
            /* opening braces, just push */
            if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '[')
                temp += s.charAt(i);
            
            if(s.charAt(i) == ')')
            {
                if(temp.length() == 0)
                    return false;
                
                char last = temp.charAt(temp.length()-1);
                if(last != '(')
                    return false;
                temp = temp.substring(0, temp.length()-1);
            }
            
            if(s.charAt(i) == '}')
            {
                if(temp.length() == 0)
                    return false;
                
                char last = temp.charAt(temp.length()-1);
                if(last != '{')
                    return false;
                temp = temp.substring(0, temp.length()-1);
            }
            
            if(s.charAt(i) == ']')
            {
                if(temp.length() == 0)
                    return false;
                
                char last = temp.charAt(temp.length()-1);
                if(last != '[')
                    return false;
                temp = temp.substring(0, temp.length()-1);
            }
        }
        
        return temp.length() == 0;
    }
}
