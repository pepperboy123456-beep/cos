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
package dynamicprogramming.wordbreak_lc139;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    
    public static void main(String[] args) {
        String s = "leetcode";
        
        List<String> wordDict = new ArrayList<>();
        wordDict.add("leet");
        wordDict.add("code");
        
        Copied obj = new Copied();
        
        System.out.println(obj.wordBreak(s, wordDict));
    }
    
    public boolean wordBreak(String s, List<String> dict) {        
        boolean[] dp = new boolean[s.length() + 1];        
        dp[0] = true;
        
        for(int i=1; i <= s.length(); i++)
        {
            // i is always one step higher than j
            for(int j=0; j < i; j++)
            {
                System.out.println("i=="+i+",j=="+j+","+s.substring(j, i));
                if(dp[j] && dict.contains(s.substring(j, i)))
                {
                    System.out.println("setting to true...");
                    dp[i] = true;
                    break;
                }
            }
            System.out.println("");
        }
        
        return dp[s.length()];
    }
}
