/*
 * Recursive.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.longestcommonsubsequence;

/**
 * @author aftabhassan
 *
 */
public class Recursive {
    public static void main(String[] args) {
        Recursive obj = new Recursive();
        
        String a = "abcdaf";
        String b = "acbcf";
        System.out.println(obj.longestCommonSubsequence(a, b));
    }
    
    public int longestCommonSubsequence(String a, String b)
    {
        return longestCommonSubsequence(a, b, a.length()-1, b.length()-1);
    }
    public int longestCommonSubsequence(String a, String b, int i, int j)
    {
        if(i < 0 || j < 0)
            return 0;
        
        if(a.charAt(i) == b.charAt(j))
            return 1 + longestCommonSubsequence(a, b, i-1, j-1);
        else
            return Math.max(longestCommonSubsequence(a, b, i-1, j), longestCommonSubsequence(a, b, i, j-1));
             
    }
}
