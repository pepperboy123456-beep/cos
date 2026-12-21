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
public class Aftab {
    public static void main(String[] args) {
        String str = "2-4A0r7-4k";
        
        Aftab obj = new Aftab();
        
        System.out.println(obj.licenseKeyFormatting(str, 3));
    }
    
    public String licenseKeyFormatting(String str, int k) {

        StringBuffer output = new StringBuffer();
        
        int i = str.length()-1;
        int kk = k;
        while( i>=0 )
        {
            char c = str.charAt(i);
            if(c == '-')
            {
                i--;
                continue;
            }
                
            if(kk == 0)
            {
                output.insert(0, "-");
                kk = k;
            }

            kk--;
            output.insert(0, Character.toUpperCase(c));
            i--;
        }
        
        return String.valueOf(output);
    }
}
