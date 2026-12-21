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
public class Practice {
    public static void main(String[] args) {
//        String[] words = { "wrt",
//                "wrf",
//                "er",
//                "ett",
//                "rftt" };
//        String[] words = {"wrt","wrf","er","ett","rftt"};
//        String[] words = {"abc","ab","a"};
        String[] words = {"za","zb","ca","cb"};
        Practice obj = new Practice();
        
        System.out.println(obj.alienOrder(words));
    }
    
    public String alienOrder(String[] words) {
        String output = "";
        
        Hashtable<Character, HashSet<Character>> inComingNodes = new Hashtable<>();
        Hashtable<Character, HashSet<Character>> outGoingNodes = new Hashtable<>();
        for(int i = 0;i<words.length;i++)
        {
            for(int j = 0;j<words[i].length();j++)
            {
                inComingNodes.put(words[i].charAt(j), new HashSet<Character>());
                outGoingNodes.put(words[i].charAt(j), new HashSet<Character>());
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
                    HashSet<Character> inComingNodesHere = inComingNodes.get(next.charAt(j));
                    inComingNodesHere.add(current.charAt(j));
                    inComingNodes.put(next.charAt(j), inComingNodesHere);
                    
                    HashSet<Character> outGoingNodesHere = outGoingNodes.get(current.charAt(j));
                    outGoingNodesHere.add(next.charAt(j));
                    outGoingNodes.put(current.charAt(j), outGoingNodesHere);                    
                    break;
                }
            }
        }
        
        Queue<Character> toDo = new LinkedList<>();
        for(Character node : outGoingNodes.keySet())
        {
            if(inComingNodes.get(node).size() == 0)
            {
                toDo.add(node);
            }
        }
        while(toDo.size() > 0)
        {
            Character current = toDo.poll();
            output += current;
            for(Character neighbor : outGoingNodes.get(current))
            {
                inComingNodes.get(neighbor).remove(current);

                if(inComingNodes.get(neighbor).size() == 0)
                    toDo.add(neighbor);
            }            
        }
        
        if(output.length() == outGoingNodes.keySet().size())
            return output;
        return "";
    }
}
