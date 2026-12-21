/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.clonegraph_lc133.rev1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


/**
 * @author aftabhassan
 * http://stackoverflow.com/questions/43554667/is-there-a-difference-between-cloning-a-directed-graph-v-s-cloning-an-undirected
 */
/**
 * Definition for undirected graph.
 * class UndirectedGraphNode {
 *     int label;
 *     List<UndirectedGraphNode> neighbors;
 *     UndirectedGraphNode(int x) { label = x; neighbors = new ArrayList<UndirectedGraphNode>(); }
 * };
 */
public class Practice {
    
    public static void main(String[] args) {
        
        Practice obj = new Practice();
        
        UndirectedGraphNode node0 = new UndirectedGraphNode(0);
        UndirectedGraphNode node1 = new UndirectedGraphNode(1);
        UndirectedGraphNode node2 = new UndirectedGraphNode(2);
        
        // Test Case 1
        node0.neighbors.add(node1);
        node1.neighbors.add(node0);
        
        node0.neighbors.add(node2);
        node2.neighbors.add(node0);
        
        node2.neighbors.add(node1);
        node1.neighbors.add(node2);
        
        node2.neighbors.add(node2);
        
        // Test Case 2
//        node1.neighbors.add(node2);
//        node2.neighbors.add(node1);        

        UndirectedGraphNode clonedNode = obj.cloneGraph(node1);
        System.out.print("original : ");
        obj.bfs( node1 );
        System.out.println("");
        
        System.out.print("cloned : ");
        obj.bfs( clonedNode );
        System.out.println("");        
    }
    
    public UndirectedGraphNode cloneGraph(UndirectedGraphNode node) {
        if(node == null)
            return null;
        
        Hashtable<UndirectedGraphNode, UndirectedGraphNode> lookUpTable = new Hashtable<>();
        lookUpTable.put(node, new UndirectedGraphNode(node.label));
        Queue<UndirectedGraphNode> toDo = new LinkedList<>();
        toDo.add(node);
                
        // Remember : all the nodes in the lookUpTable are already cloned 
        while(toDo.size() > 0)
        {
            UndirectedGraphNode current = toDo.poll();
            UndirectedGraphNode currentClone = lookUpTable.get(current);
            
            for(int i = 0;i<current.neighbors.size();i++)
            {
                UndirectedGraphNode neighbor = current.neighbors.get(i);
                
                if(!lookUpTable.containsKey(neighbor))
                {
                    UndirectedGraphNode neighborClone = new UndirectedGraphNode(neighbor.label);
                    lookUpTable.put(neighbor, neighborClone);
                    toDo.add(neighbor);
                }
                
                UndirectedGraphNode neighborClone = lookUpTable.get(neighbor);
                currentClone.neighbors.add(neighborClone);                
            }
        }
        
        return lookUpTable.get(node);
    }
    
//    public UndirectedGraphNode cloneGraph(UndirectedGraphNode node) {
//        if(node == null)
//            return null;
//        
//        Hashtable<UndirectedGraphNode, UndirectedGraphNode> lookUpTable = new Hashtable<>();
//        HashSet<UndirectedGraphNode> visited = new HashSet<>();
//        Queue<UndirectedGraphNode> toDo = new LinkedList<>();
//        toDo.add(node);
//        visited.add(node);
//        
//        // In every iteration of while loop
//        // 1. Make clone of current node, add to lookUpTable
//        // 2. Make clone of all children, add to lookUpTable
//        while(toDo.size() > 0)
//        {
//            UndirectedGraphNode current = toDo.poll();
//            UndirectedGraphNode currentClone = new UndirectedGraphNode(current.label);
//            lookUpTable.put(current, currentClone);
//            
//            for(int i = 0;i<current.neighbors.size();i++)
//            {
//                UndirectedGraphNode neighbor = current.neighbors.get(i);
//                UndirectedGraphNode neighborClone = lookUpTable.getOrDefault(neighbor, new UndirectedGraphNode(neighbor.label));
//                lookUpTable.put(neighbor, neighborClone);
//                currentClone.neighbors.add(neighborClone);
////                neighborClone.neighbors.add(currentClone);
//                
//                if(!visited.contains(neighbor))
//                {
//                    visited.add(neighbor);
//                    toDo.add(neighbor);
//                }                    
//            }
//        }
//        
//        return lookUpTable.get(node);
//    }
    
    public void bfs(UndirectedGraphNode node)
    {
        Queue<UndirectedGraphNode> toDo = new LinkedList<>();
        toDo.add(node);
        HashSet<UndirectedGraphNode> visited = new HashSet<>();
        visited.add(node);
        
        while(toDo.size() > 0)
        {
            UndirectedGraphNode current = toDo.poll();
            System.out.print(current.label + " ");
            
            for(int i = 0;i<current.neighbors.size();i++)
            {
                UndirectedGraphNode neighbor = current.neighbors.get(i);
                if(!visited.contains(neighbor))
                {
                    visited.add(neighbor);
                    toDo.add(neighbor);
                }                    
            }
        }
    }
    
    static class UndirectedGraphNode
    {        
        int label;
        List<UndirectedGraphNode> neighbors;
        public UndirectedGraphNode(int x)
        { 
            label = x;
            neighbors = new ArrayList<UndirectedGraphNode>();
        }    
        
        @Override
        public String toString()
        {
            return String.valueOf(label);
        }
    }
}
