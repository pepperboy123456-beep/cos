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
public class Practice2 {
    public static void main( String[] args ) {
//        String string = "aabbbcccbab";
//        String string = "abcdddacbef";
//        String string = "abaccc";
//        String string = "abaaccccc";
        String string = "abcaddddd";
        
        Practice2 obj = new Practice2();
        
        System.out.println( obj.lengthOfLongestSubstringKDistinct( string, 3 ) );
    }
    
    public int lengthOfLongestSubstringKDistinct(String str, int k)
    {
        if(str == null || str.length() == 0 || k == 0)
            return 0;
        
        int maxLength = 0;
        Hashtable<Character, Integer> countTbl = new Hashtable<>();
        int i = 0;
        for(i = 0;i<str.length() && countTbl.size() <=k;i++)
        {
            if(countTbl.size() == k && !countTbl.containsKey(str.charAt(i)))
                break;
            
            char c = str.charAt(i);
            countTbl.put(c, countTbl.getOrDefault(c, 0)+1);
        }
        maxLength = i;
        
        int low = 0;
        while(i < str.length())
        {
            char c = str.charAt(i);
            countTbl.put(c, countTbl.getOrDefault(c, 0)+1);
            while(low <= i && countTbl.size() > k)
            {
                countTbl.put(str.charAt(low), countTbl.get(str.charAt(low))-1);
                
                if(countTbl.get(str.charAt(low)) == 0)
                    countTbl.remove(str.charAt(low));
                
                low++;
            }
            maxLength = Math.max(maxLength, i-low+1);
            i++;
        }        
        return maxLength;
    }
}
