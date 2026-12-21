/*
 * UsingCombinations.java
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
public class TLE_UsingCombinations {
    public static void main(String[] args) {
        TLE_UsingCombinations obj = new TLE_UsingCombinations();
        
        System.out.println(obj.generateAbbreviations("word"));
    }
    
    //[, d, r, rd, o, od, or, ord, w, wd, wr, wrd, wo, wod, wor, word]
//    [, 3, 2, 23, 1, 13, 12, 123, 0, 03, 02, 023, 01, 013, 012, 0123]
    public List<String> generateAbbreviations(String word)
    {
        if(word.length() == 0)
        {
            List<String> output = new ArrayList<>();
            output.add("");
            return output;
        }
            
        List<String> combinations = helper(word, 0);
        List<String> output = new ArrayList<>();
        
        for(int i = 0;i<combinations.size();i++)
        {
            int count = 0;
            String s = combinations.get(i);
            String sNew = "";
            
            if(s.equals(""))
                sNew = String.valueOf(word.length());
            
            else
            {
                int j = 0,w=0;
                for(;j<s.length();w++)
                {
                    if(!((int)s.charAt(j)-'0' == w))
                    {
                        count++;
                    }
                    else
                    {
                        if(count > 0)
                            sNew += String.valueOf(count);
                        sNew += word.charAt((int)s.charAt(j)-'0');
                        j++;
                        count = 0;
                    }
                }
                
                if(count > 0)
                    sNew += String.valueOf(count);
                
                if(w != word.length())
                    sNew += String.valueOf(word.length()-w);
            }

            output.add(sNew);
        }
        
        return output;
    }
    
    public List<String> helper(String word, int j)
    {
        if(j == word.length())
        {
            List<String> output = new ArrayList<>();
            output.add("");
            return output;
        }
        
        List<String> rec = helper(word, j+1);
        List<String> ret = new ArrayList<>();
        ret.addAll(rec);
        for(int i = 0;i<rec.size();i++)
        {
            String s = rec.get(i);
            s = String.valueOf(j) + s;
            ret.add(s);
        }
        
        return ret;
    }
}
