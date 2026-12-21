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
package dynamicprogramming.wordbreak_lc139;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class PracticeRecursive_TLE {
    public static void main(String[] args) {
        String s = "leetcode";
        
        List<String> wordDict = new ArrayList<>();
        wordDict.add("leet");
        wordDict.add("code");
        
        PracticeRecursive_TLE obj = new PracticeRecursive_TLE();
        
        System.out.println(obj.wordBreak(s, wordDict));
    }
    
    public boolean wordBreak(String s, List<String> wordDict) {
        
        if(wordDict.contains(s))
            return true;
        
        for(int i = 0;i<s.length();i++)
        {
            String word = s.substring(0, i+1);
            String remainder = s.substring(i+1);            
            if(wordDict.contains(word) && wordBreak(remainder, wordDict))
                return true;
        }
        return false;
    }
}
