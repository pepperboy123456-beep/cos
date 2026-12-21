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
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        
        String s = "abpcplea";
        
        List<String> list = new ArrayList<>();
        
        // "ale","apple","monkey","plea"
        list.add("ale");
        list.add("apple");
        list.add("monkey");
        list.add("plea");
        
//        list.add("2");
//        list.add("1");
//        list.add("3215");
//        list.add("404");
        
        Practice obj = new Practice();
        
        System.out.println(obj.findLongestWord(s, list));
    }
    
    public String findLongestWord(String s, List<String> d) {
        
        if(s == null || s.length() == 0 || d.size() == 0)
            return "";
        
        // "If there are more than one possible results, return longest word with smallest lexicographical order."
        // Arrange the words in the dictionary such that longer words come before shorter
        // But if two words have the same length, arrange in increasing lex order        
        Collections.sort(d, new Comparator<String>(){
            @Override
            public int compare(String s1, String s2)
            {
                if(s1.length() > s2.length())
                    return -1;
                else if(s1.length() < s2.length())
                    return 1;
                else
                {
                    if(s1.compareTo(s2) <= 0)
                        return -1;
                    return 1;
                }
            }
        });
                
        for(int i = 0;i<d.size();i++)
        {
            int pos = 0;
            String str = d.get(i);
            for(int j = 0;j<s.length();j++)
            {
                if(s.charAt(j) == str.charAt(pos))
                    pos++;
                
                // It's already sorted in the ideal "expected output" order
                // so the first to have all characters is the answer
                if(pos == str.length())
                    return str;
            }            
        }
        
        // If there is no possible result, return the empty string.
        return "";
    }
}
