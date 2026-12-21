/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package tries.addandsearchworddatastructuredesign_lc211.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    
    TrieNode root;
    
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        /*
         * ["WordDictionary","addWord","addWord","addWord","search","search","search","search"]
           [[],               ["bad"],  ["dad"],  ["mad"],  ["pad"], ["bad"], [".ad"], ["b.."]]
         */
        obj.addWord("bad");
        obj.addWord("dad");
        obj.addWord("mad");
        
        System.out.println(obj.search("pad"));
//        System.out.println(obj.search("bad"));
//        System.out.println(obj.search(".ad"));
//        System.out.println(obj.search("b.."));
    }    
    
    /** Initialize your data structure here. */
    public Practice() {
        root = new TrieNode();
    }
    
    /** Adds a word into the data structure. */
    public void addWord(String word) {
        TrieNode current = root;
        for(int i = 0;i<word.length();i++)
        {
            char ch = word.charAt(i);
            if(!current.children.containsKey(ch))
                current.children.put(ch, new TrieNode());
            current = current.children.get(ch);
        }
        current.endOfWord = true;
    }
    
    /** Returns if the word is in the data structure.
     * A word could contain the dot character '.' to represent any one letter. */
    public boolean search(String word) {
        return search(word, -1, root);
    }
    public boolean search(String word, int i, TrieNode current) {
        if(current == null)
            return false;
        
        if(i == word.length()-1)
            return current.endOfWord == true;
        
        char ch = word.charAt(i+1);
        if(ch == '.')
        {
            for(Character ch1 : current.children.keySet()) 
            {
                boolean rec = search(word, i+1, current.children.get(ch1));
                if(rec == true)
                    return true;
            }
        }
        else
            return search(word, i+1, current.children.get(ch));
        return false;
    }
}
