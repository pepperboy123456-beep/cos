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
public class PracticeIterative {
    
    public static void main(String[] args) {
        String s = "leetcode";
        
        List<String> wordDict = new ArrayList<>();
        wordDict.add("leet");
        wordDict.add("code");
        
        PracticeIterative obj = new PracticeIterative();
        
        System.out.println(obj.wordBreak(s, wordDict));
    }
    
    public boolean wordBreak(String s, List<String> dict) {        
        
        boolean[] dp = new boolean[s.length()+1];
        dp[0] = true;
                
        for(int i = 1;i<=s.length();i++)
        {
            for(int j = 0;j<i;j++)
            {
                String left = s.substring(0, j);
                String right = s.substring(j, i);
                
                if(dp[j] && dict.contains(right))
                {
                    dp[i] = true;
                    break;
                }                    
            }
        }
        
        return dp[s.length()];
    }
}
