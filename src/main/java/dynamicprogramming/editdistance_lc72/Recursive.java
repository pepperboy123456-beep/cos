/*
 * Recursive.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.editdistance_lc72;

/**
 * @author aftabhassan
 *
 */
public class Recursive {
    public static void main(String[] args) {
        Recursive obj = new Recursive();
        
        String word1 = "word1";
        String word2 = "wre2b";
        System.out.println(obj.minDistance(word1, word2));
    }
    
    public int minDistance(String word1, String word2) {
        return minDistance(word1, word2, word1.length()-1, word2.length()-1);
    }
    
    public int minDistance(String word1, String word2, int i, int j) {
        if(i < 0 && j < 0)
            return 0;
        
        if(i < 0)
            return j+1;
        
        if(j < 0)
            return i+1;
        
        if(word1.charAt(i) == word2.charAt(j))
            return 0 + minDistance(word1, word2, i-1, j-1);
        
        else
        {
            int insert = 1 + minDistance(word1, word2, i, j-1);
            int update = 1 + minDistance(word1, word2, i-1, j-1);
            int delete = 1 + minDistance(word1, word2, i-1, j);
            return Math.min(insert, Math.min(update, delete));
        }        
    }
}
