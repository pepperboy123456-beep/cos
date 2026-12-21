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
public class PracticeNaive {
    public static void main( String[] args ) {

        PracticeNaive obj = new PracticeNaive();

//      String[] sentences = {"hello","world"};
//        System.out.println( obj.wordsTyping( sentences, 2, 8 ) );
        
        String[] sentences = {"a", "bcd", "e"};
        System.out.println( obj.wordsTyping( sentences, 3, 6 ) );
    }
    
    public int wordsTyping(String[] sentence, int rows, int cols) {
                
        int vacant = cols;
        int runningIndex = 0;
        int currentWordIndex = 0;
        int count = 0;
        int row = 0;
        while(row < rows)
        {
            if(sentence[currentWordIndex].length() > cols)
                return 0;
            
            vacant -= sentence[currentWordIndex].length();
            if(vacant < 0)
            {
                vacant = cols;
                row++;
            }                
            else
            {
                vacant--;
                if(currentWordIndex == sentence.length-1)                    
                    count++;
                runningIndex++;
                currentWordIndex = runningIndex%sentence.length;
            }            
        }
        return count;
    }
}
