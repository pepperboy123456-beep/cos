/*
 * TopologicalSort.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.topologicalsort.basics.rev1;

import java.util.HashSet;
import java.util.Hashtable;
import java.util.Stack;

/**
 * @author aftabhassan
 * https://www.youtube.com/watch?v=ddTC4Zovtbc
 * https://www.youtube.com/watch?v=Q9PIxaNGnig
 * 
 * Instead of using a Stack, could use a List, and Collections.reverse
 * https://sites.google.com/site/indy256/algo/topological_sorting
 * 
 * Instead of using a Set, could just make use of the visited flag in Node
 */
public class PracticeDFSIterative2 {
  
    public static void main(String[] args) {
        PracticeDFSIterative2 obj = new PracticeDFSIterative2();
        
        int[][] edges = { {0,2}, {1,2}, {2,3}, {1,4}, {3,5}, {3,6}, {4,6}, {6,7} };
//        int[][] edges = { {0,1}, {1,2} };
        
        Stack<Integer> output = obj.topologicalSort( edges );
        while(output.size() > 0)
        {
            System.out.print( output.pop() + " ");
        }
        System.out.println("");
    }
    
    public Stack<Integer> topologicalSort(int[][] edges)
    {
        if(edges == null || edges.length == 0)
            return new Stack<>();
        
        Hashtable<Integer, HashSet<Integer>> graph = new Hashtable<>();        
        for(int i = 0;i<edges.length;i++)
        {
            HashSet<Integer> neighbors = graph.getOrDefault(edges[i][0], new HashSet<>());
            neighbors.add(edges[i][1]);
            graph.put(edges[i][0], neighbors);
        }

        Stack<Integer> output = new Stack<>();
        HashSet<Integer> visited = new HashSet<>();
        
        for(Integer node : graph.keySet())
        {
            if(visited.contains(node))
                continue;
            
            Stack<Integer> toDo = new Stack<>();
            toDo.add(node);
            visited.add(node);
            Stack<Integer> outputHere = topologicalSortHelper(toDo, visited, graph);
            System.out.println("node : " + node + ", outputHere : " + outputHere);
            output.addAll(outputHere);
        }
        return output;
    }
    public Stack<Integer> topologicalSortHelper(Stack<Integer> toDo, HashSet<Integer> visited, Hashtable<Integer, HashSet<Integer>> graph)
    {
        Stack<Integer> outputHere = new Stack<>();
        while(toDo.size() > 0)
        {
            Integer node = toDo.peek();
            
            HashSet<Integer> neighbors = graph.get(node);
            if(neighbors == null)
            {
                outputHere.add(toDo.pop());
                continue;
            }
                
            boolean allChildrenExplored = true;
            for(Integer neighbor : neighbors)
            {
                if(!visited.contains(neighbor))
                {
                    allChildrenExplored = false;
                    visited.add(neighbor);
                    toDo.push(neighbor);
                }
            }
            if(allChildrenExplored)
                outputHere.add(toDo.pop());
        }
        return outputHere;
    }
}
