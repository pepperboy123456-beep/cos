/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.longestcommonsubstring;

/**
 * @author aftabhassan
 *
 */
public class Recursive_MOREWORKNEEDED {
    public static void main(String[] args) {
        Recursive_MOREWORKNEEDED obj = new Recursive_MOREWORKNEEDED();
        
        String a = "abcdaf";
        String b = "zbcdf";
        
        System.out.println(obj.longestCommonSubstring(a, b));
    }
    
    public int longestCommonSubstring(String a, String b)
    {
        return longestCommonSubstring(a, b, a.length()-1, b.length()-1);
    }
    public int longestCommonSubstring(String a, String b, int i, int j)
    {
        if(i < 0 || j < 0)
            return 0;
        
        if(a.charAt(i) == b.charAt(j))
            return 1 + longestCommonSubstring(a, b, i-1, j-1);
        
        else
        {
            return Math.max(longestCommonSubstring(a, b, i-1, j), longestCommonSubstring(a, b, i, j-1));
        }
    }
    
    class Return
    {
        boolean isSubstring;
        int substringContribution;
        int max;
    }
}
