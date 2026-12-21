/*
 * Greedy.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.sentencescreenfitting_lc418.rev1;

/**
 * @author aftabhassan
 *
 */
public class CopiedDP {
    public static void main( String[] args ) {
        String[] sentences = {"hello","world"};
//        String[] sentences = {"a"};
        CopiedDP obj = new CopiedDP();
        
        System.out.println( obj.wordsTyping( sentences, 2, 11 ) );
    }
    
    public int wordsTyping(String[] sentence, int rows, int cols)
    {
        int[] dp = new int[sentence.length];
        int n = sentence.length;
        for(int i = 0, prev = 0, len = 0; i < sentence.length; ++i)
        {
            // remove the length of previous word and space
            if(i != 0 && len > 0)
                len -= sentence[i - 1].length() + 1;
            
            // calculate the start of next line.
            // it's OK the index is beyond the length of array so that 
            // we can use it to count how many words one row has.
            while(len + sentence[prev % n].length() <= cols)
                len += sentence[prev++ % n].length() + 1;
            
            dp[i] = prev;
        }
        
        int count = 0;
        for(int i = 0, k = 0; i < rows; ++i)
        {
            // count how many words one row has and move to start of next row.
            // It's better to check if d[k] == k but I find there is no test case on it. 
            // if(dp[k] == k) return 0;
            count += dp[k] - k;
            k = dp[k] % n;
        }
        
        // divide by the number of words in sentence
        return count / n;
    }
}
