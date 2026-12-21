/*
 * IKMockInterview_Lakshmi.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.topologicalsort.courseschedule_lc207.rev1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
class IKMockInterview_Lakshmi {
    public static void main(String[] args) {
      IKMockInterview_Lakshmi obj = new IKMockInterview_Lakshmi();
      String[] pair1 = {"0","1"};
      String[] pair2 = {"0","2"};
      String[] pair3 = {"1","3"};
      String[] pair4 = {"2","3"};
      
      String[] pair5 = {"3","4"};
      String[] pair6 = {"0","4"};
      
      String[] pair7 = {"1","5"};
      String[] pair8 = {"2","5"};
      
      String[] pair9 = {"4","6"};
      String[] pair10 = {"5","6"};
      
      ArrayList<String[]> pairs = new ArrayList<>();
      pairs.add(pair1);
      pairs.add(pair2);
      pairs.add(pair3);
      pairs.add(pair4);
      pairs.add(pair5);
      pairs.add(pair6);
      pairs.add(pair7);
      pairs.add(pair8);
      pairs.add(pair9);
      pairs.add(pair10);
          
      ArrayList<String> output = obj.courseDependancy(pairs);
      System.out.println(output);    
    }
      
      
      /*
            0-------
           / \     |
          1   2    
          \   /
            3
            |
            4------- 
      
      */
    public ArrayList<String> courseDependancy(ArrayList<String[]> pairs)
    {
      ArrayList<String> output = new ArrayList<String>();
    
      if(pairs == null || pairs.size() == 0)
        return null;
      
      // Create graph a -> b,c
      Hashtable<String, HashSet<String>> graph = new Hashtable<>();
      for(int i = 0;i<pairs.size();i++)
      {
        String from = pairs.get(i)[0];
        String to = pairs.get(i)[1];
        
        HashSet<String> neighbors = graph.getOrDefault(from, new HashSet<String>());
        
        // // to->from
        // if(graph.getOrDefault(to, new HashSet<String>()).contains(from))
        //   return null;
        
        neighbors.add(to);//from->to
      }
              
      if(hasCycle(graph))
        return null;
      
      // Topological Sort
      // 1. create indegree and outdegree
      Hashtable<String, Integer> inDegreeTable = new Hashtable<>();
      Hashtable<String, HashSet<String>> outDegreeTable = new Hashtable<>();
      for(int i = 0;i<pairs.size();i++)
      {
        inDegreeTable.put(pairs.get(i)[0], 0);
        inDegreeTable.put(pairs.get(i)[1], 0);
      }
      
      for(int i = 0;i<pairs.size();i++)
      {
        String from = pairs.get(i)[0];
        String to = pairs.get(i)[1];
        
        inDegreeTable.put(to, inDegreeTable.get(to) + 1);
        
        HashSet<String> neighbors = outDegreeTable.getOrDefault(from, new HashSet<String>());
        neighbors.add(to);
        outDegreeTable.put(from, neighbors);
      }
      
      //debug
      System.out.println("debug : inDegreeTable");
      for(String string : inDegreeTable.keySet())
      {
         System.out.println(string + ":" + inDegreeTable.get(string));
      }
                            System.out.println("");
      System.out.println("debug : outDegreeTable");
      for(String string : outDegreeTable.keySet())
      {
         System.out.println(string + ":" + outDegreeTable.get(string));
      }
      
      // 2. start with 0 indegree nodes
      Queue<String> toDo = new LinkedList<>();
      for(String string : inDegreeTable.keySet())
      {
        if(inDegreeTable.get(string) == 0)
          toDo.add(string);
      }
      
      while(toDo.size() > 0)
      {
        String current = toDo.poll();
        output.add(current);
        
        HashSet<String> neighbors = outDegreeTable.getOrDefault(current, new HashSet<String>());
        for(String neighbor : neighbors)
        {
          inDegreeTable.put(neighbor, inDegreeTable.get(neighbor) - 1);
          
          if(inDegreeTable.get(neighbor) == 0)
            toDo.add(neighbor);
        }
      }
          
      return output;
    }
    
    public boolean hasCycle(Hashtable<String, HashSet<String>> graph)
    {
      return false;
    }
  }
