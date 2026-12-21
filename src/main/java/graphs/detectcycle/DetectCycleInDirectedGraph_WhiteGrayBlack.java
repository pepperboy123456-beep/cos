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
 * https://github.com/mission-peace/interview/blob/master/src/com/interview/graph/CycleInDirectedGraph.java
 */
public class DetectCycleInDirectedGraph_WhiteGrayBlack {
    
    Graph g;
    
    public DetectCycleInDirectedGraph_WhiteGrayBlack() {
        g = new Graph();
    }
    
    public static void main(String[] args) {
        
        int[][] edges = { {0,1}, {1,2}, {0,2} };
//        int[][] edges = { {0,1}, {1,2}, {2,0} };
        DetectCycleInDirectedGraph_WhiteGrayBlack obj = new DetectCycleInDirectedGraph_WhiteGrayBlack();
       
        obj.g.constructGraph(edges);
        System.out.println(obj.findCycleWhiteGrayBlackMethod());
    }
    
    public boolean findCycleWhiteGrayBlackMethod()
    {
        HashSet<GraphNode> nodes = new HashSet<>();
        for(Integer node : g.nodes.keySet())
            nodes.add(g.nodes.get(node));
        
        HashSet<GraphNode> graySet = new HashSet<>();// nodes in progress
        HashSet<GraphNode> blackSet = new HashSet<>();// nodes completely visited, and found to have no cycles
        for(GraphNode node : nodes)
        {
            if(blackSet.contains(node))
                continue;
            
            if(findCycleWhiteGrayBlackMethodHelper(node, graySet, blackSet) == true)
                return true;
        }
        
        return false;        
    }
    public boolean findCycleWhiteGrayBlackMethodHelper(GraphNode node, HashSet<GraphNode> graySet, HashSet<GraphNode> blackSet)
    {
        if(blackSet.contains(node))
            return false;
        if(graySet.contains(node))
            return true;
        
        graySet.add(node);
        for(GraphNode neighbor : node.neighbors)
        {
            if(findCycleWhiteGrayBlackMethodHelper(neighbor, graySet, blackSet) == true)
                return true;
        }
        
        graySet.remove(node);
        blackSet.add(node);
        return false;
    }
    
}
