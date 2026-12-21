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

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class TrieNode {
    Character ch;//only for debugging purposes
    Hashtable<Character, TrieNode> children;
    boolean endOfWord;
    
    /**
     * 
     */
    public TrieNode(Character ch) {
        this.ch = ch;//only for debugging purposes
        children = new Hashtable<>();
        endOfWord = false;
    }
    
    @Override
    public String toString()
    {
        return "["+ch+"]" + "->[" + this.children.keySet()+"]";
    }
}
