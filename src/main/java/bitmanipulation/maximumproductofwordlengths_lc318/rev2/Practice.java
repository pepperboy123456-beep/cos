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
package bitmanipulation.maximumproductofwordlengths_lc318.rev2;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main( String[] args ) {
        String[] words = {"abc", ""};
        
        Practice obj = new Practice();
        System.out.println( obj.maxProduct( words ) );
    }
    
    public int maxProduct(String[] words) {
        
        if(words == null || words.length == 0)
            return 0;
        
        int max = 0;        
        int[] presence = new int[words.length];
        
        for(int i = 0;i<words.length;i++)
        {
            for(int j = 0;j<words[i].length();j++)
            {
                presence[i] = presence[i] | (1 << (words[i].charAt(j)-'a') );
            }
        }
        
        for(int i = 0;i<words.length;i++)
        {
            for(int j = i+1;j<words.length;j++)
            {
                if( (presence[i]&presence[j]) == 0)
                {
                    max = Math.max(max, words[i].length() * words[j].length() );
                }
            }
        }
        
        return max;
    }
}
