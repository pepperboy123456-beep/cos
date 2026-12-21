/*
 * MinimumWindowSubstringaftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package slidingwindow.minimumwindowsubstring_lc76.rev2;

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
/*
 * https://leetcode.com/problems/minimum-window-substring/
 * 
 * http://www.lifeincode.net/programming/leetcode-minimum-window-substring-java/
 * http://articles.leetcode.com/finding-minimum-window-in-s-which/
 * http://www.geeksforgeeks.org/find-the-smallest-window-in-a-string-containing-all-characters-of-another-string/
 */
public class Solution {
    public static void main( String[] args ) {
        Solution obj= new Solution();
        
        String str = "baaxxcbad";
        String target = "abc";
        System.out.println( obj.minWindow( str, target ) );
    }
    
    public String minWindow( String str, String target )
    {
        if(str == null || str.length() == 0 || target == null || target.length() == 0)
            return "";
        
        String output = "";
        int start = 0;
        int min = Integer.MAX_VALUE;
        Hashtable<Character, Integer> targetTable = new Hashtable<>();
        Hashtable<Character, Integer> foundTable = new Hashtable<>();
        for(int i = 0;i<target.length();i++)
        {
            char ch = target.charAt(i);
            if(targetTable.containsKey(ch))
                targetTable.put(ch, targetTable.get(ch)+1);
            else
                targetTable.put(ch, 1);
        }
        
        int foundCounter = 0;
        for(int end= 0;end<str.length();end++)
        {
            char chE = str.charAt(end);
            
            // this could be a required character - could be because, it might be excess of a required character
            if(targetTable.containsKey(chE))
            {
                if(foundTable.get(chE) == null)
                {
                    foundTable.put(chE, 1);
                    foundCounter++;
                }
                    
                else if(foundTable.get(chE) < targetTable.get(chE))
                {
                    foundTable.put(chE, foundTable.get(chE)+1);
                    foundCounter++;
                }
                
                else
                {
                    foundTable.put(chE, foundTable.get(chE)+1);
                }
            }
            
            // start optimizing
            // 1. remove characters that are not required
            // 2. remove excess instances of characters that are not required 
            if(foundCounter == target.length())
            {
                char chS = str.charAt(start);
                // You can stop this inner while loop as soon as you find the first character whose
                // foundTable.get(chS) == targetTable.get(chS) because,
                // say aaabbbaaaaaaaaaaac, abc
                // you stop at the last b, although you have excess a, because if you went any further, and tried
                // to remove those a, you would have to lose b
                while(!targetTable.containsKey(chS) || foundTable.get(chS) > targetTable.get(chS))
                {
                    if(targetTable.containsKey(chS) && foundTable.get(chS) > targetTable.get(chS))
                        foundTable.put(chS, foundTable.get(chS)-1);
                    start++;
                    chS = str.charAt(start);
                }
                
                int subStringLength = end-start+1;
                if(subStringLength < min)
                {
                    min = subStringLength;
                    output = str.substring(start, end+1);
                }
            }
        }
        
        return output;
    }
}
