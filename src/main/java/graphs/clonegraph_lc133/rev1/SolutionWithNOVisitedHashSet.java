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

import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;

import graphs.graphtraversals.GraphNode;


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
public class SolutionWithNOVisitedHashSet {
    
    public static void main(String[] args) {
        
        SolutionWithNOVisitedHashSet obj = new SolutionWithNOVisitedHashSet();
        
        GraphNode node0 = new GraphNode(0);
        GraphNode node1 = new GraphNode(1);
        GraphNode node2 = new GraphNode(2);
        
        node0.neighbors.add(node1);
        node1.neighbors.add(node0);
        
        node0.neighbors.add(node2);
        node2.neighbors.add(node0);
        
        node2.neighbors.add(node1);
        node1.neighbors.add(node2);
        
        node2.neighbors.add(node2);
        
        GraphNode clonedNode = obj.cloneGraph(node0); 
        obj.bfs( clonedNode );
    }
    
    public GraphNode cloneGraph(GraphNode referencePointNode) {
        
        if(referencePointNode == null)
            return null;
        
        Queue<GraphNode> toDo = new LinkedList<>();
        Hashtable<GraphNode, GraphNode> table = new Hashtable<>();
        
        toDo.add(referencePointNode);
        table.put(referencePointNode, new GraphNode(referencePointNode.val));
        
        while(toDo.size() > 0)
        {
            GraphNode node = toDo.poll();
            GraphNode clonedNode = table.get(node);
            
            for(int i = 0;i<node.neighbors.size();i++)
            {
                // getting the neighbor
                GraphNode neighbor = node.neighbors.get(i);
                GraphNode clonedNeighbor = null;
                if(table.containsKey(neighbor))
                    clonedNeighbor = table.get(neighbor);
                else
                {
                    // proceeding with bfs
                    if(!table.containsKey(neighbor))
                    {
                        toDo.add(neighbor);
                    }
                    
                    clonedNeighbor = new GraphNode(neighbor.val);
                    table.put(neighbor, clonedNeighbor);
                }
                   
                // making the clone connection
                clonedNode.neighbors.add(clonedNeighbor);
            }
        }
        
        return table.get(referencePointNode);
    }
    
    public void bfs( GraphNode node )
    {
        HashSet<GraphNode> visited = new HashSet<>();
        Queue<GraphNode> toDo = new LinkedList<>();
        toDo.add(node);
        visited.add(node);
        
        while(toDo.size() > 0)
        {
            GraphNode current = toDo.poll();
            System.out.println(current);
            
            for(int i = 0;i<current.neighbors.size();i++)
            {
                GraphNode neighbor = current.neighbors.get(i);
                if(!visited.contains(neighbor))
                {
                    visited.add(neighbor);
                    toDo.add(neighbor);
                }
            }
            
        }
    }
}