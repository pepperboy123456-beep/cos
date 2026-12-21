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
package dynamicprogramming.decodeways_lc91;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        System.out.println(obj.numDecodings("10"));
    }
  
    public int numDecodings(String s) {
        if(s == null || s.length() == 0) {
            return 0;
        }
        
        int[] dp = new int[s.length()];
        dp[0] = s.charAt(0)=='0'?0:1;
        if(s.length() == 1)
            return dp[0];
        if(Integer.valueOf(s.substring(0, 2)) >= 11 && Integer.valueOf(s.substring(0, 2)) <= 26)
            dp[1] = 2;
        else
            dp[1] = dp[0];
        
        for(int i = 2;i<s.length();i++)
        {
            int oneComponent = (s.charAt(i)!='0')?dp[i-1]:0;
            int twoComponent = 0;
            if(Integer.valueOf(s.substring(i-2, i)) >= 11 && Integer.valueOf(s.substring(i-2, i)) <= 26)
                twoComponent = dp[i-2];
            dp[i] = oneComponent+twoComponent;
        }
        
        return dp[s.length()-1];
    }
}
