package tries.findwordsanditssubstringsindictionary_ikmock3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;

/*
 * StringsQuestions.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */

/**
 * @author aftabhassan
 *
 */
public class StringsQuestions {
    Trie trie;
    
    /**
     * 
     */
    public StringsQuestions() {
        trie = new Trie();
    }
    
    public static void main(String[] args) {
        
    }
    
    //input : this a string question
    // a b c d e f
    //dict : ["string","hello", "world", "s a s", "quick", "is"]
    //output : ["thi", "this","string"]
    
    public ArrayList<String> findWordsInDictionaryOptimized(String str, HashSet<String> dictionary)
    {
        ArrayList<String> output = new ArrayList<String>();
        
        HashSet<Character> splittingCharacters = new HashSet<>();
        splittingCharacters.add(' ');
        splittingCharacters.add(',');
        splittingCharacters.add('.');
                
        // main for loop that finds every word in given string
        // n
        int low = 0;
        for(int i = 0;i<=str.length();i++)
        {
            if(i == str.length() || splittingCharacters.contains(str.charAt(i)))
            {
                String word = str.substring(low, i);
                low = i + 1;
                
                //
                
                findWordsHelperOptimized(output, word, dictionary);
            }
        }
        
        return output;
    }
   
    public void findWordsHelperOptimized(ArrayList<String> output, String word, HashSet<String> dictionary)
    {
//        // n2
//        for(int i = 0;i<word.length();i++)            
//        {
//            for(int j = i+1;j<word.length();j++)
//            {
//                // O(1)
//                if(dictionary.contains(word.substring(i, j)))
//                    output.add(word.substring(i, j));
//            }
//        }        
        
        // n2
        /*
         *        q
         *      u
         *     i
         *    c
         *   k
         *   _
         *   
         *        new word : question
         */
        for(int i = 0;i<word.length();i++)            
        {
//            if()
        }        
    }
    
    //input : this a string question
    // a b c d e f
    //dict : ["string","hello", "world", "s a s", "quick", "is"]
    //output : ["thi", "this","string"]
    
    // thi
    
    //       t
    //   h    
    // i      e
    //        _
    // _    
    // s
    // _
    
    
}

class Trie
{
    TrieNode root;
    
    /**
     * 
     */
    public Trie() {
        root = new TrieNode();
    }
    
  //["string","hello", "world", "s a s", "quick", "is"]
    public void createTrieFromDictWords(HashSet<String> dictionary)
    {
        TrieNode currentNode = root;
        
        /*
         *                               /
         *                        t
         * 
         *                  h
         *                  
         *              i         e
         *                        _
         *          s        
         *          _
         * 
         */
        //this
        for(String word : dictionary)
        {
            for(int j = 0;j<word.length();j++)
            {
                char currentCharacter = word.charAt(j);
                
                if(!currentNode.children.containsKey(currentCharacter))                    
                    currentNode.children.put(currentCharacter, new TrieNode());
                
                currentNode = currentNode.children.get(currentCharacter); 
            }
            currentNode.endOfWord = true;
        }
    }
    
    public ArrayList<String> getPrefixWords(String stem)
    {
        ArrayList<String> prefixWords = new ArrayList<String>();
        
        return prefixWords;
    }
}

class TrieNode
{
    Hashtable<Character, TrieNode> children;
    boolean endOfWord;
    
    /**
     * 
     */
    public TrieNode() {
        this.children = new Hashtable<>();
        this.endOfWord = false;
    }
    
}
