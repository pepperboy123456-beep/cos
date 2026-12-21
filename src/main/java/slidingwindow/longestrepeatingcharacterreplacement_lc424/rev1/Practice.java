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
package slidingwindow.longestrepeatingcharacterreplacement_lc424.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        String s = "AAACBCB";
        int k = 2;
        
        System.out.println(obj.characterReplacement(s, k));
    }
    
    public int characterReplacement(String s, int k)
    {
        int[] occurrences = new int[26];//only uppercase
        int maxOccurrence = 0;
        int maxLengthOfSubstring = 0;
        int low = 0;
        for(int i = 0;i<s.length();i++)
        {
            occurrences[s.charAt(i)-'A']++;            
            maxOccurrence = Math.max(maxOccurrence, occurrences[s.charAt(i)-'A']);
            
            // leave the character which occurs maximum times alone, and try replacing all the other characters
            // with this maxOccurrence occurring character
            while(i-low+1-maxOccurrence > k)
            {
                occurrences[s.charAt(low)-'A']--;
                low++;
            }
            
            maxLengthOfSubstring = Math.max(maxLengthOfSubstring, i-low+1);          
        }
        
        return maxLengthOfSubstring;
    }
}
