/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.longestwordindictionarythroughdeleting_lc524.rev1;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class SolutionWithoutSorting {
    public static void main(String[] args) {
        
        String s = "abpcplea";
        
        List<String> list = new ArrayList<>();
        
        // "ale","apple","monkey","plea"
        list.add("ale");
        list.add("apple");
        list.add("monkey");
        list.add("plea");
        
        SolutionWithoutSorting obj = new SolutionWithoutSorting();
        
        System.out.println(obj.findLongestWord(s, list));
    }
    
    public String findLongestWord(String s, List<String> dictionary) {
         
        String output = "";
        for(int i = 0;i<dictionary.size();i++)
        {
            String option = dictionary.get(i);
            
            int pos = 0;
            for(int j = 0;j<s.length();j++)
            {
                if( (pos<option.length()) && (s.charAt(j) == option.charAt(pos)) )
                    pos++;
            }
            
            // satisfies minimum criteria, that the entire word could be formed by deleting characters in
            // the original given string
            if(pos == option.length())
            {
                if( (pos > output.length()) || (pos == output.length() && option.compareTo(output)<0) )
                    output = option;    
            }
        }
        
        return output;
    }
}
