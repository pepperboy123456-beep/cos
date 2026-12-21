/*
 * WordLadder1LetterChange_LC127_Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.wordladder1letterchange_lc127.rev0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class SingleEndedBFSAftab {
        
    public static void main( String[] args ) {
        SingleEndedBFSAftab obj = new SingleEndedBFSAftab();
        
        ArrayList<String> dict = new ArrayList<>(Arrays.asList( "hot","dot","dog","lot","log","cog" ));
        System.out.println( obj.ladderLength( "hit", "cog", dict ) );
    }
    
    public int ladderLength(String beginWord, String endWord, ArrayList<String> wordList) {
        
        Queue<String> parentQueue = new LinkedList<>();
        Queue<String> childQueue = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();
        
        parentQueue.add(beginWord);
        
        int count = 1;
        while(parentQueue.size() > 0)
        {
            while(parentQueue.size() > 0)
            {
                String word = parentQueue.poll();
                visited.add(word);
                
                if(word.equals(endWord))
                    return count;
                
                for(int i = 0;i<word.length();i++)
                {
                    char[] wordArray = word.toCharArray();
                    char c = wordArray[i];
                    for(int j = 0;j<26;j++)
                    {
                        wordArray[i] = (char)(j+'a');
                        String check = String.valueOf(wordArray);
                        if(!visited.contains(check) && wordList.contains(check))
                            childQueue.add(check);
                    }
                    wordArray[i] = c;
                }
            }
            
            parentQueue.addAll(childQueue);
            childQueue.clear();
            count++;
        }
        
        return -1;
    }
}
