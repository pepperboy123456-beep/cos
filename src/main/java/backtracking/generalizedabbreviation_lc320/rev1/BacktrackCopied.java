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
public class BacktrackCopied {
    public static void main(String[] args) {
        BacktrackCopied obj = new BacktrackCopied();
        
        System.out.println(obj.generateAbbreviations("word"));
    }
    
    public List<String> generateAbbreviations(String word){
        List<String> ret = new ArrayList<String>();
        backtrack(ret, word, 0, "", 0);

        return ret;
    }

    private void backtrack(List<String> ret, String word, int i, String str, int count){
        if(i==word.length()){
            if(count > 0) str += count;
            ret.add(str);
        }
        else{
            backtrack(ret, word, i + 1, str + (count>0 ? count : "") + word.charAt(i), 0);//printing character
            backtrack(ret, word, i + 1,              str                             ,count + 1);//not printing character, adding numbers
        }
    }
}
