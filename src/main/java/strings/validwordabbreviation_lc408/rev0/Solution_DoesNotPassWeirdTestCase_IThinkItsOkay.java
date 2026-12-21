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
package strings.validwordabbreviation_lc408.rev0;

/**
 * @author aftabhassan
 *
 */
public class Solution_DoesNotPassWeirdTestCase_IThinkItsOkay {
    public static void main(String[] args) {
        Solution_DoesNotPassWeirdTestCase_IThinkItsOkay obj = new Solution_DoesNotPassWeirdTestCase_IThinkItsOkay();
        
//        String word = "apple";
//        String abbr = "a2le";
        
//        String word = "a";
//        String abbr = "2";
        
//        String word = "internationalization";
//        String abbr = "i12iz4n";
        
        String word = "a";
        String abbr = "01";
        
        System.out.println(obj.validWordAbbreviation(word, abbr));
    }
    
    public boolean validWordAbbreviation(String word, String abbr) {
        
        int num = 0; 
        int position = 0;
        for(int i =0;i<abbr.length();i++)
        {
            char c = abbr.charAt(i);
            
            if(c>='0' && c<='9')
                num = num*10 + c-'0';
                            
            else
            {
                position += num;
                if(position >= word.length())
                    return false;
                if(abbr.charAt(i) != word.charAt(position))
                    return false;
                
                num = 0;
                position++;
            }
        }
        
        position += num;
        if(position > word.length())
            return false;
        
        return true;
    }
}
