/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.wildcardmatching_lc44;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
             
        String str = "";
        String pattern = "asdasd";
        
        System.out.println(obj.isMatch(str, pattern));
    }
    
    public boolean isMatch(String str, String pattern) {
        int i = 0;
        for(int j = 0;j<pattern.length();j++)
        {
            if(pattern.charAt(j) == '?')
            {
                if(i == str.length())
                    return false;
                i++;
            }                
            else if(pattern.charAt(j) == '*')
            {
                if(j == pattern.length()-1)
                    return true;
                char next = pattern.charAt(j+1);
                while(i<str.length() && str.charAt(i) != next)
                    i++;
                if(i == str.length())
                    return false;
            }
            else
            {
                if(i == str.length() || (pattern.charAt(j) != str.charAt(i)))
                    return false;
                i++;
            }
        }
        if(i == str.length())
            return true;
        return false;
    }
}
