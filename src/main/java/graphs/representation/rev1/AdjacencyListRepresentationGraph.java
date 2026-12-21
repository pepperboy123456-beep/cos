/*
 * AdjacencyListRepresentationGraph.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.representation.rev1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class AdjacencyListRepresentationGraph {
    
    Hashtable<String, ArrayList<String>> graph = new Hashtable<>();
    
    public static void main(String[] args) {
        AdjacencyListRepresentationGraph obj = new AdjacencyListRepresentationGraph();
     
        obj.addEdge("A", "B");
        obj.addEdge("A", "C");
        
        obj.addEdge("B", "A");
        obj.addEdge("B", "E");
        obj.addEdge("B", "C");
        obj.addEdge("B", "D");
        
        obj.addEdge("C", "A");
        obj.addEdge("C", "B");
        obj.addEdge("C", "E");
        
        obj.addEdge("D", "F");
        obj.addEdge("D", "E");
        obj.addEdge("D", "B");
        
        obj.addEdge("E", "C");
        obj.addEdge("E", "F");
        obj.addEdge("E", "D");
        obj.addEdge("E", "B");
        
        obj.addEdge("F", "D");
        obj.addEdge("F", "E");
        
        obj.bfs();
        
    }
    
    public void addEdge(String from, String to)
    {
        if(!graph.containsKey(from))
            graph.put(from, new ArrayList<>());
        
        graph.get(from).add(to);
    }
    
    public void bfs()
    {
        HashSet<String> visited = new HashSet<>();
        
        for(String node : graph.keySet())
        {
            if(!visited.contains(node))
            {
                visited.add(node);
                bfsHelper(node, visited);
            }
        }
    }
    public void bfsHelper( String node, HashSet<String> visited)
    {
        Queue<String> toDo = new LinkedList<>();
        toDo.add(node);
        visited.add(node);
        
        while(toDo.size() > 0)
        {
            String current = toDo.poll();
            System.out.println(current + " ");
            
            for(String neighbor : graph.get(current))
            {
                if(!visited.contains(neighbor))
                {
                    visited.add(neighbor);
                    toDo.add(neighbor);
                }
            }
        }
    }
}
