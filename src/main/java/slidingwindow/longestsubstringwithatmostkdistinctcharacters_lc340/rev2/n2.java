/*
 * LongestSubstringWithAtMostKDistinctCharacters_LC340.java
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

import java.util.HashSet;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class n2 {
    public static void main( String[] args ) {
        n2 obj = new n2();
        System.out.println( obj.lengthOfLongestSubstringKDistinct( "eceba", 2 ) );
    }
    
    public int lengthOfLongestSubstringKDistinct(String s, int k) {
        int max = 0;
        
        for(int i = 0;i<s.length();i++)
        {
            Set<Character> visited = new HashSet<>();
            int count = 0;
            for(int j = i;j<s.length();j++)
            {
                if(!visited.contains( s.charAt( j ) ))
                {
                    count++;
                    visited.add( s.charAt( j ) );
                }
                
                if(count > k)
                {
                    max = Math.max( max, (j-1)-i + 1);
                    break;
                }
            }
            
            if(count <= k)
                max = Math.max( max, s.length()-i );
        }
        
        return max;
    }
}
