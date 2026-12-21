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
public class Practice {
    public static void main( String[] args ) {
        Practice obj= new Practice();
        
//        String str = "baaxxcbad";
//        String target = "abc";
        
        String str = "ADOBECODEBANC";
        String target = "ABC";
        
        System.out.println( obj.minWindow( str, target ) );
    }
    
    public String minWindow(String str, String sub) {
        if(str == null || sub == null || str.length() == 0 || sub.length() == 0)
            return null;
        
        String output = "";
        int foundCounter = 0;
        Hashtable<Character, Integer> strHashTable = new Hashtable<>();
        Hashtable<Character, Integer> subHashTable = new Hashtable<>();
        for(int i = 0;i<sub.length();i++)
        {
            char c = sub.charAt(i);            
            subHashTable.put(c, subHashTable.getOrDefault(c, 0) + 1);
        }
        
        for(int i = 0, low = 0;i<str.length();i++)
        {
            char c = str.charAt(i);
            if(subHashTable.containsKey(c))
            {
                strHashTable.put(c, strHashTable.getOrDefault(c, 0)+1);
                
                if(strHashTable.get(c) <= subHashTable.get(c))
                    foundCounter++;
            }
            
            // start optimizing, removing t
            if(foundCounter == sub.length())
            {
                while(subHashTable.get(str.charAt(low)) == null || strHashTable.get(str.charAt(low)) > subHashTable.get(str.charAt(low)))
                {
                    // second case
                    if(subHashTable.containsKey(str.charAt(low)) && strHashTable.get(str.charAt(low)) > subHashTable.get(str.charAt(low)))
                    {
                        strHashTable.put(str.charAt(low), strHashTable.get(str.charAt(low))-1);
                    }
                    
                    // irrespective of first case or second case
                    low++;
                }
             
                // By the time, it comes out of the while loop, it's local optimized
                // comparing
                if(output.equals("") || ((i-low+1) < output.length()))
                    output = str.substring(low, i+1);
            }           
        }
        
        return output;
    }
}
