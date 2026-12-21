/*
 * DetectCyleinUndirectedGraph.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.detectcycle;

import java.util.HashSet;

import graphs.graphtraversals.Graph;
import graphs.graphtraversals.GraphNode;

/**
 * @author aftabhassan
 *
 */
public class DetectCycleInUndirectedGraph_DFS {
    
    Graph g;
    
    public DetectCycleInUndirectedGraph_DFS() {
        g = new Graph();
    }
    
    public static void main(String[] args) {
//        int[][] edges = { {0,1}, {1,0}, {1,2}, {2, 1}, {0,2}, {2,0} };
        int[][] edges = { {0,1}, {1,0}, {2,0}, {0, 2} };
       DetectCycleInUndirectedGraph_DFS obj = new DetectCycleInUndirectedGraph_DFS();
       
       obj.g.constructGraph(edges);
       
       System.out.println(obj.detectCycleDFS());
    }
    
    // https://github.com/mission-peace/interview/blob/master/src/com/interview/graph/CycleUndirectedGraph.java
    public boolean detectCycleDFS()
    {
        HashSet<GraphNode> visited = new HashSet<>();
        for(Integer node : g.nodes.keySet())
        {
            if(!visited.contains(g.nodes.get(node)))
            {
                visited.add(g.nodes.get(node));
                boolean hasCycle = detectCycleDFS(null, g.nodes.get(node), visited);
                if(hasCycle)
                    return true;   
            }
        }
        return false;                
    }
    public boolean detectCycleDFS(GraphNode parent, GraphNode current, HashSet<GraphNode> visited)
    {
        for(GraphNode neighbor : current.neighbors)
        {
            if(neighbor == parent)
                continue;
                        
            if(visited.contains(neighbor))
                return true;
            
            visited.add(neighbor);
            boolean hasCycle = detectCycleDFS(current, neighbor, visited);
            if(hasCycle)
                return true;       
        }
        return false;
    }       
}
