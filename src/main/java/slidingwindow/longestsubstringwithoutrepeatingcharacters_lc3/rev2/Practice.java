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
package slidingwindow.longestsubstringwithoutrepeatingcharacters_lc3.rev2;

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    
    public static void main(String[] args) {
        Practice obj = new Practice();
        
//        String string = "abcdabcde";
        String string = "pwwkew";
        System.out.println(obj.lengthOfLongestSubstring(string));
    }
    
    // abcabcbb
    public int lengthOfLongestSubstring(String s) {        
        int max = 0;        
        Hashtable<Character, Integer> lastOccurrenceTable = new Hashtable<>();
        
        int low = 0;
        for(int i = 0;i<s.length();i++)
        {
            char c = s.charAt(i);
            low = Math.max(low, lastOccurrenceTable.getOrDefault(c, -1) + 1);
            lastOccurrenceTable.put(c, i);
            
            max = Math.max(max, i-low+1);
        }
        
        return max;
    }
}
