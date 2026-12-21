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
public class Solution {
    public static void main( String[] args ) {
//        String string = "aabbbcccbab";
//        String string = "abcdddacbef";
//        String string = "abaccc";
        String string = "abaaccc";
        
        Solution obj = new Solution();
        
        System.out.println( obj.lengthOfLongestSubstringKDistinct( string, 2 ) );
    }
    
    public int lengthOfLongestSubstringKDistinct(String str, int k)
    {
        if(str == null || str.length() == 0 || k == 0)
            return 0;
        
        Hashtable<Character, Integer> characterCount = new Hashtable<>();
        int low = 0;
        int max = 0;
        for(int i = 0;i<str.length();i++)
        {
            // work towards a basic solution
            char c = str.charAt(i);            
            characterCount.put(c, characterCount.getOrDefault(c, 0)+1);
            
            // compete
            if(characterCount.size() <= k)
            {
                max = Math.max(max, (i-low+1));
            }
                                  
            // optimize
            while(characterCount.size() > k)
            {
                characterCount.put(str.charAt(low), characterCount.getOrDefault(str.charAt(low), 0)-1);
                
                if(characterCount.get(str.charAt(low)) == 0)
                    characterCount.remove(str.charAt(low));
                
                low++;
            }
        }
        
        return max;
    }
}
