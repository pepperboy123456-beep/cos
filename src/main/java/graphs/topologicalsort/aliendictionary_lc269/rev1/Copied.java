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

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    public static void main(String[] args) {
//        String[] words = { "wrt",
//                "wrf",
//                "er",
//                "ett",
//                "rftt" };
//        String[] words = {"wrt","wrf","er","ett","rftt"};
        String[] words = {"abc","ab","a"};
        Copied obj = new Copied();
        
        System.out.println(obj.alienOrder(words));
    }
    
    public String alienOrder(String[] words)
    {
        Map<Character, Set<Character>> map=new HashMap<Character, Set<Character>>();
        Map<Character, Integer> degree=new HashMap<Character, Integer>();
        String result="";
        if(words==null || words.length==0) return result;
        for(String s: words)
        {
            for(char c: s.toCharArray())
            {
                degree.put(c,0);
            }
        }
        
        for(int i=0; i<words.length-1; i++)
        {
            String cur=words[i];
            String next=words[i+1];
            int length=Math.min(cur.length(), next.length());
            for(int j=0; j<length; j++)
            {
                char c1=cur.charAt(j);
                char c2=next.charAt(j);
                if(c1!=c2)
                {
                    Set<Character> set=new HashSet<Character>();
                    if(map.containsKey(c1)) set=map.get(c1);
                    if(!set.contains(c2))
                    {
                        set.add(c2);
                        map.put(c1, set);
                        degree.put(c2, degree.get(c2)+1);
                    }
                    break;
                }
            }
        }
        
        Queue<Character> q=new LinkedList<Character>();
        for(char c: degree.keySet())
        {
            if(degree.get(c)==0)
                q.add(c);
        }
        
        while(!q.isEmpty())
        {
            char c=q.remove();
            result+=c;
            if(map.containsKey(c))
            {
                for(char c2: map.get(c))
                {
                    degree.put(c2,degree.get(c2)-1);
                    if(degree.get(c2)==0) q.add(c2);
                }
            }
        }
        
        if(result.length()!=degree.size()) return "";
        return result;
    }
}
