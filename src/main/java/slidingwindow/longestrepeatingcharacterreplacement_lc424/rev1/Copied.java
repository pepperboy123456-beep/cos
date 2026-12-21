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
public class Copied {
    public static void main(String[] args) {
        Copied obj = new Copied();
        
        String s = "AAACBCB";
        int k = 2;
        
        System.out.println(obj.characterReplacement(s, k));
    }
    
    public int characterReplacement(String s, int k)
    {
        int len = s.length();
        int[] count = new int[26];
        int start = 0, maxCount = 0, maxLength = 0;
        
        for (int end = 0; end < len; end++)
        {
            maxCount = Math.max(maxCount, ++count[s.charAt(end) - 'A']);
            
            while (end - start + 1 - maxCount > k)
            {
                count[s.charAt(start) - 'A']--;
                start++;
            }
            maxLength = Math.max(maxLength, end - start + 1);
        }
        return maxLength;
    }
}
