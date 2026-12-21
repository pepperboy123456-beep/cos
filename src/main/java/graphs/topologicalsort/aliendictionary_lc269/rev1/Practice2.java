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
package graphs.topologicalsort.aliendictionary_lc269.rev1;

import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class Practice2 {
    public static void main(String[] args) {
        String[] words = {"wrt","wrf","er","ett","rftt","te"};
//        String[] words = {"bsusz","rhn","gfbrwec","kuw","qvpxbexnhx","gnp","laxutz","qzxccww"};
//        String[] words = {"abc","ab","a"};
//        String[] words = {"za","zb","ca","cb"};
        Practice2 obj = new Practice2();
        
        System.out.println(obj.alienOrder(words));
    }
    
    public String alienOrder(String[] words) {        
        String output = "";
        if(words == null || words.length == 0)
            return output;
        
        Hashtable<Character, HashSet<Character>> outDegreeTable = new Hashtable<>();
        Hashtable<Character, Integer> inDegreeTable = new Hashtable<>();
        for(int i = 0;i<words.length;i++)
        {
            for(int j = 0;j<words[i].length();j++)
            {
                inDegreeTable.put(words[i].charAt(j), 0);
            }
        }
        
        for(int i = 0;i<words.length-1;i++)            
        {
            String current = words[i];
            String next = words[i+1];
            
            for(int j = 0;j<Math.min(current.length(), next.length());j++)
            {
                if(current.charAt(j) != next.charAt(j))
                {
                    HashSet<Character> neighbors = outDegreeTable.getOrDefault(current.charAt(j), new HashSet<>());                    
                    if(!neighbors.contains(next.charAt(j)))//aftab : important
                    {   
                        // This does not work to solve the "" expected output case, because
                        // if you see here
                        //       
                        //       |-----\
                        // b->r->g->k->q
                        // So here q contains g, and it's only indirectly that g contains q, but the
                        // outDegreeTable does not know that
//                        if(outDegreeTable.get(next.charAt(j))!=null && outDegreeTable.get(next.charAt(j)).contains(current.charAt(j)))
//                            return "";
                        
                        neighbors.add(next.charAt(j));
                        outDegreeTable.put(current.charAt(j), neighbors);
                        
                        inDegreeTable.put(next.charAt(j), inDegreeTable.get(next.charAt(j))+1);
                    }
                    break;//important, otherwise, since it was already present, it was looking at the
                          //next corresponding characters in [rftt,te] from i/p:{"wrt","wrf","er","ett","rftt","te"};
                }
            }
        }
        
        Queue<Character> toDo = new LinkedList<>();
        for(Character ch : inDegreeTable.keySet())
        {
            if(inDegreeTable.get(ch) == 0)
                toDo.add(ch);
        }
        
        while(toDo.size() > 0)
        {
            char ch = toDo.poll();
            output += ch;
            
            HashSet<Character> neighbors = outDegreeTable.get(ch);
            if(neighbors != null)
            {
                for(Character neighbor : neighbors)
                {
                    inDegreeTable.put(neighbor, inDegreeTable.get(neighbor)-1);
                    
                    if(inDegreeTable.get(neighbor) == 0)
                        toDo.add(neighbor);
                }
            }            
        }
       
        for(Character ch : inDegreeTable.keySet())
        {
            if(inDegreeTable.get(ch) != 0)
                return "";
        }
        
        return output;
    }
}
