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
public class Practice2 {
    public static void main( String[] args ) {
        Practice2 obj= new Practice2();
        
        String str = "baaxxcbad";
        String target = "abc";
        
//        String str = "ab";
//        String target = "b";
        
        System.out.println( obj.minWindow( str, target ) );
    }
    
    public String minWindow(String str, String sub) {
        if(str == null || sub == null || str.length() == 0 || sub.length() == 0)
            return null;
                
        Hashtable<Character, Integer> subStringOccurrenceCount = new Hashtable<>();
        for(int i = 0;i<sub.length();i++)
        {
            char c = sub.charAt(i);
            subStringOccurrenceCount.put(c, subStringOccurrenceCount.getOrDefault(c, 0)+1);
        }
        
        String output = str;
        int foundCounter = 0;
        int low = 0;
        Hashtable<Character, Integer> strStringOccurrenceCount = new Hashtable<>();
        for(int i = 0;i<str.length();i++)
        {
            char c = str.charAt(i);
            strStringOccurrenceCount.put(c, strStringOccurrenceCount.getOrDefault(c, 0)+1);
            if(subStringOccurrenceCount.get(c)!=null && strStringOccurrenceCount.get(c) <= subStringOccurrenceCount.get(c))
                foundCounter++;
            
            // time to optimize
            if(foundCounter == sub.length())
            {
                while(subStringOccurrenceCount.get(str.charAt(low)) == null || strStringOccurrenceCount.get(str.charAt(low)) > subStringOccurrenceCount.get(str.charAt(low)))
                {
                    if(subStringOccurrenceCount.get(str.charAt(low)) != null)
                        strStringOccurrenceCount.put(str.charAt(low), strStringOccurrenceCount.get(str.charAt(low))-1);
                    low++;
                }
                
                if((i-low+1) < output.length())
                    output = str.substring(low, i+1);
            }
        }
        
        return foundCounter==sub.length()?output:"";
    }
}
