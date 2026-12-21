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
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        System.out.println(obj.generateAbbreviations("word"));
//        System.out.println(obj.generateAbbreviations("ab"));
    }
    
    public List<String> generateAbbreviations(String word) {
        
        List<String> output = new ArrayList<>();
        generateAbbreviations(word, 0, 0, "", output);
        
        return output;
    }
    
    public void generateAbbreviations(String word, int pos, int count, String outputStr, List<String> output) {
        
        if(pos == word.length())
        {
            output.add(outputStr+((count>0)?String.valueOf(count):""));
            return;
        }
        
        // empty the buffer, enough of procrastinating
        generateAbbreviations(word, pos+1, 0, outputStr+((count>0)?String.valueOf(count)+word.charAt(pos):word.charAt(pos)), output);
        
        // keep procrastinating
        generateAbbreviations(word, pos+1, count+1, outputStr, output);
    }
}
