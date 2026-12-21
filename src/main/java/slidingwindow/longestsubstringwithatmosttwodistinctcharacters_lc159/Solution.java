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
package slidingwindow.longestsubstringwithatmosttwodistinctcharacters_lc159;

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        
        Solution obj = new Solution();
        
        System.out.println(obj.lengthOfLongestSubstringTwoDistinct("cdaba"));
    }
    
    public int lengthOfLongestSubstringTwoDistinct(String s) {
        
        return lengthOfLongestSubstringTwoDistinct(s, 2);
    }
    
    public int lengthOfLongestSubstringTwoDistinct(String s, int k) {
        
        Hashtable<Character, Integer> lastOccurrenceTable = new Hashtable<>();
        String maxString = "";
        int start = 0;
        for(int end = 0; end<s.length();end++)
        {
            if(lastOccurrenceTable.size() <= k)
                lastOccurrenceTable.put(s.charAt(end), end);
            
            if(lastOccurrenceTable.size() > k)
            { 
                // remove the smallest index, and associated character from the Hashtable
                int minIndex = Integer.MAX_VALUE;
                for(int val : lastOccurrenceTable.values())
                    minIndex = Math.min(minIndex, val);
                
                lastOccurrenceTable.remove(s.charAt(minIndex));
                start = minIndex+1;
            }
            
            maxString = s.substring(start, end+1).length()>maxString.length()?s.substring(start, end+1):maxString;
        }
        
        return maxString.length();
    }
}
