/*
 * UsingLongIntSum_Diff.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package bitmanipulation.findthedifference_lc389.rev1;

/**
 * @author aftabhassan
 *
 */
public class UsingBits {
    public static void main(String[] args) {
        
    }
    
    public char findTheDifference(String s, String t) {
            
        char ch = t.charAt(t.length()-1);
        for(int i = 0;i<s.length();i++)
        {
            ch ^= s.charAt(i);
            ch ^= t.charAt(i);
        }
        
        return ch;
    }
}
