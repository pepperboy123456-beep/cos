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

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class TwoEndBFSCopied {
        
    public static void main( String[] args ) {
        TwoEndBFSCopied obj = new TwoEndBFSCopied();
        
        Set<String> dict = new HashSet<>(Arrays.asList( "hot","dot","dog","lot","log","cog" ));
        System.out.println( obj.ladderLength( "hit", "cog", dict ) );
        
//        Set<String> dict = new HashSet<>(Arrays.asList( "abc","abd","xyz" ));
//        System.out.println( obj.ladderLength( "abc", "abd", dict ) );
    }
    
    public int ladderLength(String beginWord, String endWord, Set<String> wordList) {
        Set<String> beginSet = new HashSet<String>(), endSet = new HashSet<String>();

        int len = 1;
        System.out.println("len=="+len);
        System.out.println("");
        int strLen = beginWord.length();
        HashSet<String> visited = new HashSet<String>();
        
        beginSet.add(beginWord);
        endSet.add(endWord);
//        while (!beginSet.isEmpty() && !endSet.isEmpty())
        while (beginSet.size() > 0 || endSet.size() > 0)
            //actually AND or OR does not matter if it is a connected graph
        {
            System.out.println("beginSet == " + beginSet);
            System.out.println("endSet == " + endSet);
            
            if (beginSet.size() > endSet.size())
            {
                Set<String> set = beginSet;
                beginSet = endSet;
                endSet = set;
                System.out.println("swap happened");
            }

            Set<String> temp = new HashSet<String>();
            for (String word : beginSet)
            {
                char[] chs = word.toCharArray();

                for (int i = 0; i < chs.length; i++)
                {
                    for (char c = 'a'; c <= 'z'; c++)
                    {
                        char old = chs[i];
                        chs[i] = c;
                        String target = String.valueOf(chs);

                        if (endSet.contains(target))
                        {
                            return len + 1;
                        }

                        if (!visited.contains(target) && wordList.contains(target))
                        {
                            temp.add(target);
                            visited.add(target);
                        }
                        chs[i] = old;
                    }
                    
                    System.out.println("trying next position");
                }
                
                System.out.println("trying next word");
            }

            beginSet = temp;
            len++;
            
            System.out.println("len=="+len);
            System.out.println("");
        }
        
        return 0;
    }
}
