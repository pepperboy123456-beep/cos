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
package graphs.minimumheighttrees_lc310;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        int[][] edges = {{0, 3}, {1, 3}, {2, 3}, {4, 3}, {5, 4}};
        int n = 6;
        
        System.out.println(obj.findMinHeightTrees(n, edges));
        System.out.println("done");
    }
    
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        
        if(n == 1)
        {
            List<Integer> output = new ArrayList<>();
            output.add(0);
            return output;
        }
        
        List<Integer> leaves = new ArrayList<>();
        List<Set<Integer>> adjList = new ArrayList<>(n);
        for (int i = 0; i < n; ++i)
            adjList.add(new HashSet<>());
        for(int i = 0;i<edges.length;i++)
        {
            adjList.get(edges[i][0]).add(edges[i][1]);
            adjList.get(edges[i][1]).add(edges[i][0]);
        }
        
        for(int i = 0;i<adjList.size();i++)
        {
            if(adjList.get(i).size() == 1)
                leaves.add(i);
        }
        
        while(n > 2)
        {
            n -= leaves.size();
            List<Integer> newLeaves = new ArrayList<>();
            for(int i : leaves)
            {
                int j = adjList.get(i).iterator().next();
                adjList.get(j).remove(i);
                if(adjList.get(j).size() == 1)
                    newLeaves.add(j);
            }
            leaves = newLeaves;
        }
        
        return leaves;
    }
}
