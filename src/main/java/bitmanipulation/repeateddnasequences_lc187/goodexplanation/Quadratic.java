/*
 * Quadratic.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package bitmanipulation.repeateddnasequences_lc187.goodexplanation;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Quadratic {
     
    public static void main( String[] args ) {
        String s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT";
        
        Quadratic obj = new Quadratic();
        
        
        System.out.println( obj.findRepeatedDnaSequences( s ) );
    }
    
    public List<String> findRepeatedDnaSequences(String s) {
        HashSet<String> output = new HashSet<>();
        
        HashSet<String> substrings = new HashSet<>();
        
        for(int i = 0;i<=s.length()-10;i++)
        {
            if(substrings.contains( s.substring( i, i+10 ) ))
                output.add( s.substring( i, i+10 ) );
            else
                substrings.add( s.substring( i, i+10 ) );
        }
        
        return new ArrayList<String>(output);
    }
}
