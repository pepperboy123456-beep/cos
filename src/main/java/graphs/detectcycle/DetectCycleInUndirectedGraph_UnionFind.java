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

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class DetectCycleInUndirectedGraph_UnionFind {
    
    public static void main(String[] args) {
        
        // Note that here, since you're not looking at a graph, but just edges, only one direction is enough
        // and our parent[sourceA] = sourceB representation makes it look like both are connected
      int[][] edges = { {0,1}, {1,2} };
//      int[][] edges = { {0,1}, {1,2}, {2,0} };
       DetectCycleInUndirectedGraph_UnionFind obj = new DetectCycleInUndirectedGraph_UnionFind();
       
       System.out.println(obj.unionFindAlgorithm(3, edges));
    }
    
    public boolean unionFindAlgorithm(int n, int[][] edges)
    {
        Hashtable<Integer, Integer> parent = new Hashtable<>();
        for(int i = 0;i<edges.length;i++)
        {
            int fromSet = findSet(edges[i][0], parent);
            int toSet = findSet(edges[i][1], parent);
            
            if(fromSet == toSet)
                return true;
                        
            parent.put(toSet, fromSet);
        }
        return false;
    }
    public int findSet(int node, Hashtable<Integer, Integer> parent)
    {
        while(parent.containsKey(node))
        {
            node = parent.get(node);
        }
        return node;
    }      
}
