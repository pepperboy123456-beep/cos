/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.detectcapital_lc520.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public boolean detectCapitalUse(String word) {
        
        if(word.toLowerCase().equals(word) || word.toUpperCase().equals(word) || ( word.substring(1,word.length()).toLowerCase().equals(word.substring(1,word.length())) && word.charAt(0) >= 'A' && word.charAt(0) <= 'Z' ) )
            return true;
        return false;    
         
        // boolean allCaps = true;
        // boolean allSmall = true;
        // for(int i= 0;i<word.length;i++)
        // {
        //     if(word.charAt(i) >= 'A' && word.charAt(i) <= 'Z')
        //         allCaps &= true;
                
        //     if(word.charAt(i) >= 'a' && word.charAt(i) <= 'z')
        //         allSmall &= true;
        // }
        
        // if(allCaps == true)
        //     return true;
        // if(allSmall == true)
        //     return true;
        
    }
}
