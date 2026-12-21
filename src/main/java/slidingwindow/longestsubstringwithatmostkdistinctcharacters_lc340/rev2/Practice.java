/*
 * LinearAftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package slidingwindow.longestsubstringwithatmostkdistinctcharacters_lc340.rev2;

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main( String[] args ) {
//        String string = "aabbbcccbab";
//        String string = "abcdddacbef";
//        String string = "abaccc";
        String string = "abaaccc";
        
        Practice obj = new Practice();
        
        System.out.println( obj.lengthOfLongestSubstringKDistinct( string, 2 ) );
    }
    
    public int lengthOfLongestSubstringKDistinct(String str, int k)
    {
        if(str == null || str.length() == 0 || k == 0)
            return 0;
        
        int max = 0;
        int low = 0;
        Hashtable<Character, Integer> countTbl = new Hashtable<>();
        
        for(int i = 0;i<str.length();i++)
        {
            char c = str.charAt(i);
            countTbl.put(c, countTbl.getOrDefault(c, 0) + 1);
            
            // correct it and bring back to track
            while(low < str.length() && countTbl.size() > k)
            {
                char charAtLow = str.charAt(low);
                countTbl.put(charAtLow, countTbl.get(charAtLow)-1);
                
                if(countTbl.get(charAtLow) == 0)
                    countTbl.remove(charAtLow);
                
                low++;                
            }
            
            // by the time it reaches, the candidate output string will have at most k distinct characters
            max = Math.max(max, i-low+1);
        }
        
        return max;        
    }
}
