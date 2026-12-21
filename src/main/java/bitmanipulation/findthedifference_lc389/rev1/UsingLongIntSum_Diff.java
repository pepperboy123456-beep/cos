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
public class UsingLongIntSum_Diff {
    public static void main(String[] args) {
        
    }
    
    public char findTheDifference(String s, String t) {
        
        long sum = 0;
        for(int i = 0;i<t.length();i++)
        {
            sum += t.charAt(i);
        }
        
        for(int i = 0;i<s.length();i++)
        {
            sum -= s.charAt(i);
        }
        
        return (char)sum;
    }
}
