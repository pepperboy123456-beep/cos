/*
 * BacktrackCopied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package backtracking.generalizedabbreviation_lc320.rev1;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Practice2 {
    public static void main(String[] args) {
        Practice2 obj = new Practice2();
        
        System.out.println(obj.generateAbbreviations("word"));
//        System.out.println(obj.generateAbbreviations("ab"));
    }
    
    public List<String> generateAbbreviations(String word) {
        ArrayList<String> output = new ArrayList<>();
        
        generateAbbreviations(word, output, 0, 0, "");
        
        return output;
    }
    
    public void generateAbbreviations(String word, ArrayList<String> output, int count, int i, String current)
    {
        if(i == word.length())
        {
            output.add(current+((count>0)?String.valueOf(count):""));
            return;
        }
        
        // keep procrastinating
        generateAbbreviations(word, output, count+1, i+1, current);                
        
        // print
        if(count > 0)
            current = current + String.valueOf(count) + word.charAt(i);
        else
            current = current + word.charAt(i);
        generateAbbreviations(word, output, 0, i+1, current);
    }
}
