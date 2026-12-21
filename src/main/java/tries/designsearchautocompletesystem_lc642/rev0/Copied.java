/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package tries.designsearchautocompletesystem_lc642.rev0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * @author aftabhassan
 *
 */
public class Copied 
{            
    class TrieNode
    {
        Map<Character, TrieNode> children;
        Map<String, Integer> counts;
        boolean isWord;
        public TrieNode()
        {
            children = new HashMap<Character, TrieNode>();
            counts = new HashMap<String, Integer>();
            isWord = false;
        }
    }
    
    class Pair
    {
        String s;
        int c;
        public Pair(String s, int c)
        {
            this.s = s; this.c = c;
        }
    }
    
    TrieNode root;
    String prefix;
        
    public Copied(String[] sentences, int[] times)
    {
        root = new TrieNode();
        prefix = "";
        
        for (int i = 0; i < sentences.length; i++)
        {
            add(sentences[i], times[i]);
        }
    }
    
    private void add(String s, int count)
    {
        TrieNode curr = root;
        for (char c : s.toCharArray())// for each of the characters in the path, "i love apple", you
        {                             // ensure that "i love apple" is reachable from there
            TrieNode next = curr.children.get(c);
            if (next == null)
            {
                next = new TrieNode();
                curr.children.put(c, next);
            }
            curr = next;
            curr.counts.put(s, curr.counts.getOrDefault(s, 0) + count);// i love apple, i love banana
        }
        curr.isWord = true;
    }
    
    public List<String> input(char c)
    {
        if (c == '#')
        {
            add(prefix, 1);
            prefix = "";
            return new ArrayList<String>();
        }
        
        prefix = prefix + c;
        TrieNode curr = root;
        for (char cc : prefix.toCharArray())
        {
            TrieNode next = curr.children.get(cc);
            if (next == null)
            {
                return new ArrayList<String>();
            }
            curr = next;
        }
        
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> (a.c == b.c ? a.s.compareTo(b.s) : b.c - a.c));
        for (String s : curr.counts.keySet())
        {
            pq.add(new Pair(s, curr.counts.get(s)));
        }

        List<String> res = new ArrayList<String>();
        for (int i = 0; i < 3 && !pq.isEmpty(); i++)
        {
            res.add(pq.poll().s);
        }
        return res;
    }
}
