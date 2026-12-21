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
public class Aftab {
    
    TrieNode root;
    
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        obj.addWord("at");
        obj.addWord("and");
        obj.addWord("an");
        obj.addWord("add");

        System.out.println(obj.search("a"));//false
        System.out.println(obj.search(".at"));//false

        obj.addWord("bat");

        System.out.println(obj.search(".at"));//true
        System.out.println(obj.search("an."));//true
        System.out.println(obj.search("a.d."));//false
        System.out.println(obj.search("b."));//false
        System.out.println(obj.search("a.d"));//true
        System.out.println(obj.search("."));//false
    }    
    
    /** Initialize your data structure here. */
    public Aftab() {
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
    
    /** Returns if the word is in the data structure. A word could contain the dot character
     * '.' to represent any one letter. */
    public boolean search(String word) {
        return search(word, 0, root);
    }
    public boolean search(String word, int i, TrieNode current) {
              
        if(current == null)
            return false;
        
        if(i == word.length())
        {
            return (current.endOfWord == true);
        }
        
        char ch = word.charAt(i);
        if(ch == '.')
        {
            for(Character c : current.children.keySet())
            {
                boolean rec = search(word, i+1, current.children.get(c));
                if(rec)
                    return true;
            }
        }
        else
        {
            return search(word, i+1, current.children.get(ch));
        }
                        
        return false;
    }
}
