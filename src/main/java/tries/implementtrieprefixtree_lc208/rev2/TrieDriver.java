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
public class TrieDriver {
    
    Trie trie;
    
    public static void main(String[] args) {
        TrieDriver obj = new TrieDriver();
        obj.trie = new Trie();
        
        //insert
        System.out.println("inserting...");
        obj.trie.insert("abc");
        obj.trie.insert("abgl");
        obj.trie.insert("abcd");
        System.out.println("");

        //search
        System.out.println("searching...");
        System.out.println(obj.trie.search("abc"));
        System.out.println(obj.trie.search("abgl"));
        System.out.println(obj.trie.search("abcd"));
        System.out.println(obj.trie.search("ab"));
        System.out.println(obj.trie.search("abcf"));
        System.out.println(obj.trie.search("abf"));
        System.out.println("");

        //delete
        System.out.println("going to delete...");
        obj.trie.delete("abgl", -1, obj.trie.root);        
        System.out.println(obj.trie.search("abc"));
        System.out.println(obj.trie.search("abgl"));
        System.out.println(obj.trie.search("abcd"));
        System.out.println(obj.trie.search("abcf"));
        System.out.println(obj.trie.search("abf"));
        
        System.out.println("");
    }
}
