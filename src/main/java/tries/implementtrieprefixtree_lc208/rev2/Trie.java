/*
 * Trie.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package tries.implementtrieprefixtree_lc208.rev2;

/**
 * @author aftabhassan
 *
 */
public class Trie {
    TrieNode root;
    
    public Trie()
    {
        this.root = new TrieNode('/');
    }
    
    public void insert(String word)
    {
        TrieNode current = root;
        for(int i = 0;i<word.length();i++)
        {
            char c = word.charAt(i);
            TrieNode child = current.children.get(word.charAt(i));
            if(child == null)
            {                
                child = new TrieNode(c);
                current.children.put(c, child);
            }
            current = child;
        }
        current.endOfWord = true;
    }
    
    public boolean search(String word)
    {
        TrieNode current = root;
        for(int i = 0;i<word.length();i++)
        {
            char c = word.charAt(i);
            TrieNode child = current.children.get(c);
            if(child == null)
                return false;
            current = child;
        }
        return current.endOfWord;
    }
    
    public boolean delete(String word, int i, TrieNode current)
    {
        if(current == null)
            return false;
        
        if(i == word.length()-1)
        {
            current.endOfWord = false;
            return current.children.size() == 0;
        }
        
        //this call basically says, tell me about i+1
        boolean canDeleteChild = delete(word, i+1, current.children.get(word.charAt(i+1)));
        if(canDeleteChild)
        {
            char c = word.charAt(i+1);//remember : deleting a node is basically removing it
                                      // from it's parent's Hashtable
            current.children.remove(c);
        }
        return current.endOfWord==false && current.children.size() == 0;
    }
}
