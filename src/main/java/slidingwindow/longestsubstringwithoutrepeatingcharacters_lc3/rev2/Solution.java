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
public class Solution {
    
    public static void main(String[] args) {
        Solution obj = new Solution();
        
//        String string = "abcdabcde";
        String string = "abcdba";
        System.out.println(obj.lengthOfLongestSubstring(string));
    }
    
    // abcabcbb
    public int lengthOfLongestSubstring(String s) {
        
        Hashtable<Character, Integer> lastOccurrenceTable = new Hashtable<>();
        
        int start = 0;
        String maxString = "";
        for(int end = 0;end<s.length();end++)
        {
            char curr = s.charAt(end);
            if(lastOccurrenceTable.containsKey(curr))
            {
                start = Math.max(start, lastOccurrenceTable.get(curr)+1);
//                 start = lastOccurrenceTable.get(curr)+1; // does not work for abba
                // start = end; // does not work for dvdf
            }
            
            lastOccurrenceTable.put(curr, end);
            maxString = s.substring(start, end+1).length() > maxString.length()?s.substring(start, end+1):maxString;
        }
        
        return maxString.length();
    }
}
