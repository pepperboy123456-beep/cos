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
public class CopiedAnotherApproachWithoutSorting {
    public static void main(String[] args) {
        
        String s = "abpcplea";
        
        List<String> list = new ArrayList<>();
        
        // "ale","apple","monkey","plea"
        list.add("ale");
        list.add("apple");
        list.add("monkey");
        list.add("plea");
        
        CopiedAnotherApproachWithoutSorting obj = new CopiedAnotherApproachWithoutSorting();
        
        System.out.println(obj.findLongestWord(s, list));
    }
    
    public String findLongestWord(String s, List<String> d) {
        
        String longest = "";
        for (String dictWord : d) 
        {
            int i = 0;
            for (char c : s.toCharArray())
            {
                if (i < dictWord.length() && c == dictWord.charAt(i))
                    i++;
            }
               
            if (i == dictWord.length() && dictWord.length() >= longest.length()) 
                if (dictWord.length() > longest.length() || dictWord.compareTo(longest) < 0)
                    longest = dictWord;
        }
        return longest;
    }
}
