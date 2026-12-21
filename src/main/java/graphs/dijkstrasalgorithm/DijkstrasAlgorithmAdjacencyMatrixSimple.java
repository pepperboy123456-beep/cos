/*
 * DijkstrasAlgorithm.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.dijkstrasalgorithm;

import java.util.Arrays;
import java.util.HashSet;

/**
 * @author aftabhassan
 *
 */
public class DijkstrasAlgorithmAdjacencyMatrixSimple {
        
    public static void main(String[] args) {
        DijkstrasAlgorithmAdjacencyMatrixSimple obj = new DijkstrasAlgorithmAdjacencyMatrixSimple();
        
        int[][] graph = 
            {   {0, 4, 0, 0, 0, 0, 0, 8, 0},
                {4, 0, 8, 0, 0, 0, 0, 11, 0},
                {0, 8, 0, 7, 0, 4, 0, 0, 2},
                {0, 0, 7, 0, 9, 14, 0, 0, 0},
                {0, 0, 0, 9, 0, 10, 0, 0, 0},
                {0, 0, 4, 14, 10, 0, 2, 0, 0},
                {0, 0, 0, 0, 0, 2, 0, 1, 6},
                {8, 11, 0, 0, 0, 0, 1, 0, 7},
                {0, 0, 2, 0, 0, 0, 6, 7, 0}
               };

        obj.shortestPath(graph, 0);
    }
    
    public void shortestPath(int[][] graph, int source)
    {
        int totalDistance = 0;
        int[] dist = new int[graph.length];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;
        HashSet<Integer> finalizedVertices = new HashSet<>();
        finalizedVertices.add(source);
        int currentVertex = source;
        int nextVertex = -1;
        
        // Repeat the process for all nodes - we want to find the distance from the source to all other nodes
        // Remember : When it comes inside this loop, in each iteration, it already knows which is the currentVertex
        for(int i = 0;i<graph.length;i++)
        {
            // Two operations happening in parallel
            // 1. update distances to all non-finalized nodes, depending on this newly finalized vertex
            // 2. pick the smallest vertex
            int min = Integer.MAX_VALUE;
            for(int j = 0;j<graph[0].length;j++)
            {
                // only if not already finalized, add to competition
                if(!finalizedVertices.contains(j))
                {
                    // only if neighbor, update distance
                    // 1. update distances to all non-finalized nodes, depending on this newly finalized vertex
                    if( graph[currentVertex][j] != 0 )
                        dist[j] = Math.min(dist[j], totalDistance + graph[currentVertex][j]);
                    
                    // find the vertex with the smallest distance reachable from any of the finalized vertices so far
                    // This is where the greed comes in - at each step, you find the nearest vertex from any of the
                    // already finalized vertices so far; it doesn't have to be a neighbor of the currentVertex
                    // 2. pick the smallest vertex
                    if(dist[j] < min)
                    {
                        min = dist[j];
                        nextVertex = j;
                    }      
                }
            }
            
            currentVertex = nextVertex;
            finalizedVertices.add(nextVertex);
            totalDistance = dist[currentVertex];
        }
        
        print(dist);
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
