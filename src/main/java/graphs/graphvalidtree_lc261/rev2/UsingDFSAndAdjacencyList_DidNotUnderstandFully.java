/*
 * UsingDFSAndAdjacencyList.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.graphvalidtree_lc261.rev2;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class UsingDFSAndAdjacencyList_DidNotUnderstandFully {
    public static void main(String[] args) {
//        int[][] edges = {{0, 1}, {1, 2}, {2, 3}, {1, 3}, {1, 4}};
        int[][] edges = {{0, 1}, {0, 2}, {1, 2} };
        
        UsingDFSAndAdjacencyList_DidNotUnderstandFully obj = new UsingDFSAndAdjacencyList_DidNotUnderstandFully();
        
        System.out.println(obj.validTree(3, edges));
    }
    
    public boolean validTree(int n, int[][] edges) {
        // initialize adjacency list
        List<List<Integer>> adjList = new ArrayList<List<Integer>>(n);
        
        // initialize vertices
        for (int i = 0; i < n; i++)
            adjList.add(i, new ArrayList<Integer>());
        
        // add edges    
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0], v = edges[i][1];
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }
        
        boolean[] visited = new boolean[n];
        
        // make sure there's no cycle
        if (hasCycle(adjList, 0, visited, -1))
            return false;
        
        // make sure all vertices are connected
        for (int i = 0; i < n; i++) {
            if (!visited[i]) 
                return false;
        }
        
        return true;
    }
    
    // check if an undirected graph has cycle started from vertex u
    boolean hasCycle(List<List<Integer>> adjList, int u, boolean[] visited, int parent) {
        visited[u] = true;
        
        for (int i = 0; i < adjList.get(u).size(); i++)
        {
            int v = adjList.get(u).get(i);
            
            if (visited[v] && parent != v)
                return true;
            
            if (!visited[v] && hasCycle(adjList, v, visited, u))
                return true;
        }
        
        return false;
    }
}
