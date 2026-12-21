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
public class PracticeOptimized {
    public static void main( String[] args ) {
//        String[] sentences = {"hello","worldworldworldworldworldworld"};
//        String[] sentences = {"hello","world"};
        String[] sentences = {"hello"};
//        String[] sentences = {"a"};
        PracticeOptimized obj = new PracticeOptimized();
        
        System.out.println( obj.wordsTyping( sentences, 10000, 1 ) );
    }
    
    public int wordsTyping(String[] sentence, int rows, int cols) {        
        String str = "";        
        for(int i = 0;i<sentence.length;i++)
            str += sentence[i] + " ";
        
        int j = 0;
        for(int i = 0;i<rows;i++)
        {
            j += cols;
            if(str.charAt(j%str.length()) == ' ')
                j++;
            else
            {
                while(j>=0 && str.charAt(j%str.length()) !=' ')
                    j--;
                j++;
            }
        }
        return j/str.length();
    }
}
