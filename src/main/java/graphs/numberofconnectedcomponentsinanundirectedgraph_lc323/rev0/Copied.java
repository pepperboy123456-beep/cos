/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.numberofconnectedcomponentsinanundirectedgraph_lc323.rev0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author aftabhassan
 * 
 * Union Find algorithm : https://www.youtube.com/watch?v=mHz-mx-8lJ8
 * 
 * For each edge, make subsets using both the vertices of the edge
 * If both the vertices are in the same subset, a cycle is found
 * 
 * for each unvisited edge(u, v) in E
 *  if(find(u) == find(v))
 *      // a cycle is detected
 *  else
 *      // union (x,y)
 *      
 *  -1 initialization means that each node is the root of it's own tree, since we haven't seen any conns yet
 */
public class Copied {
    public static void main(String[] args) {
        Copied obj = new Copied();
        
        int[][] edges = {{0,1},{0,2},{1,3},{0,3},{4,5},{6,7}};
//        int[][] edges = {{0,1},{0,2},{1,3},{0,3},{4,5},{6,7},{5,7}};
        int n = 8;
        
        System.out.println(obj.countComponents(n, edges));
    }
        
    public int countComponents(int n, int[][] edges)
    {
        if (n <= 1)
            return n;
        
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < n; i++)
        {
            map.put(i, new ArrayList<>());
        }
        
        for (int[] edge : edges)
        {
            map.get(edge[0]).add(edge[1]);
            map.get(edge[1]).add(edge[0]);
        }
        
        Set<Integer> visited = new HashSet<>();
        int count = 0;
        for (int i = 0; i < n; i++)
        {
            if(!visited.contains(i))
            {
                visited.add(i);
                dfsVisit(i, map, visited);
                count++;
            }
        }
        
        return count;
    }
    
    private void dfsVisit(int i, Map<Integer, List<Integer>> map, Set<Integer> visited)
    {
        for (int j : map.get(i))
        {
            if(!visited.contains(j))
            {
                visited.add(j);
                dfsVisit(j, map, visited);
            }
        }
    }
    
}
