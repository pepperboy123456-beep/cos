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
package strings.licensekeyformatting_lc482.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        String str = "1-23456-78";
        
        Solution obj = new Solution();
        
        System.out.println(obj.licenseKeyFormatting(str, 3));
    }
    
    /*
     * Important thing to remember is that,
     * since each block is k+1 characters, or another way to think of it,
     * a '-' comes at every k+1th character, so you are supposed to mod by (k+1), and not just k
     */
    public String licenseKeyFormatting(String str, int k) {

        StringBuilder output = new StringBuilder();
        
        for(int i = str.length()-1;i>=0;i--)
        {
            if(str.charAt(i) == '-')
                continue;
            
            if(output.length()%(k+1) == k)
                output.insert(0, "-");
            output.insert(0, Character.toUpperCase(str.charAt(i)));
        }
        
        return String.valueOf(output);
    }
}
