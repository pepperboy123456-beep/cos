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

import java.util.Arrays;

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
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        int[][] edges = {{0,1},{0,2},{2,3},{2,4}};
        int n = 5;
        
        System.out.println(obj.countComponents(n, edges));
    }
        
    public int countComponents(int n, int[][] edges) {
        
        int output = 0;
        int[] track = new int[n];
        Arrays.fill(track, -1);
        
        for(int i = 0;i<edges.length;i++)
        {
            int parentA = find(track, edges[i][0]);
            int parentB = find(track, edges[i][1]);
            
            if(parentA != parentB)
                track[parentA] = parentB;
        }
        
        for(int i = 0;i<track.length;i++)
        {
            if(track[i] == -1)
                output++;
        }
       
        return output;
    }
    
    public int find( int[] track, int i )
    {
        if(track[i] == -1)
            return i;
        return find(track, track[i]);
    }
    
}
