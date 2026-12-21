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
public class Naive {
    public static void main( String[] args ) {
        String[] sentences = {"hello","world"};
//        String[] sentences = {"a"};
        Naive obj = new Naive();
        
        System.out.println( obj.wordsTyping( sentences, 2, 11 ) );
    }
    
    public int wordsTyping(String[] sentence, int rows, int cols) {
        int i = 0;
        int vacant = cols;
        int j = 0;
        int times = 0;
        
        while(i < rows)
        {
            vacant -= sentence[j%sentence.length].length();
            if(vacant < 0)
            {
                i++;
                vacant = cols;
            }
            else
            {
                vacant--;
                j++;
                
                if(j%sentence.length == 0)
                    times++;
            }
        }
        
        return times;
    }
}
