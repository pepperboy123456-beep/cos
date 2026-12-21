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
public class DijkstrasAlgorithmAdjacencyMatrixLazyButSuperSimple {
        
    public static void main(String[] args) {
        DijkstrasAlgorithmAdjacencyMatrixLazyButSuperSimple obj = new DijkstrasAlgorithmAdjacencyMatrixLazyButSuperSimple();
        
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
    
    // http://www.geeksforgeeks.org/greedy-algorithms-set-6-dijkstras-shortest-path-algorithm/
    public void shortestPath(int[][] graph, int source)
    {
        int distanceFromSource = 0;
        int[] dist = new int[graph.length];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;
        HashSet<Integer> finalizedVertices = new HashSet<>();
        
        // Repeat the process for all nodes - we want to find the distance from the source to all other nodes
        // Remember : When it comes inside this loop, it does not know which is the shortest vertex,
        //            the method findVertexWithMinDistanceFromCovered finds it for it
        for(int i = 0;i<graph.length;i++)
        {
            int currentVertex = findVertexWithMinDistanceFromCovered(dist, finalizedVertices);
            distanceFromSource = dist[currentVertex];
            finalizedVertices.add(currentVertex);
            
            // Only one operation happening
            // 1. update distances to all non-finalized nodes, depending on this newly finalized vertex
            for(int j = 0;j<graph[0].length;j++)
            {
                // only if not already finalized, add to competition
                if(!finalizedVertices.contains(j))
                {
                    // 1. update distances to all non-finalized neighbors, depending on this newly finalized vertex
                    if( graph[currentVertex][j] != 0 )// this if-condition is to check if it is a neighbor
                        dist[j] = Math.min(dist[j], distanceFromSource + graph[currentVertex][j]);      
                }
            }
        }
        
        print(dist);
    }
    
    public int findVertexWithMinDistanceFromCovered(int[] dist, HashSet<Integer> finalizedVertices)
    {
        int currentVertex = -1;
        int min = Integer.MAX_VALUE;
        for(int i = 0;i<dist.length;i++)
        {
            if(dist[i] < min && !finalizedVertices.contains(i))
            {
                min = dist[i];
                currentVertex = i;
            }
        }
        return currentVertex;
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
