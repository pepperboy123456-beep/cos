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

import java.util.Comparator;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.PriorityQueue;

/**
 * @author aftabhassan
 *
 */
public class DijkstrasAlgorithmHeapPlusHashtable {
    
    Hashtable<String, LinkedList<NodeAndDistance>> graph = new Hashtable<>();
    
    public static void main(String[] args) {
        DijkstrasAlgorithmHeapPlusHashtable obj = new DijkstrasAlgorithmHeapPlusHashtable();
        
        obj.addEdge("A", "B", 10, true);
        obj.addEdge("A", "C", 5 , true);
        obj.addEdge("B", "C", 8 , true);
        obj.addEdge("C", "E", 12 , true);
        obj.addEdge("B", "E", 6 , true);
        obj.addEdge("B", "D", 12 , true);
        obj.addEdge("D", "E", 5 , true);
        obj.addEdge("D", "F", 4 , true);
        obj.addEdge("E", "f", 6 , true);
    }
    
    public int shortestPath(String source, String dest)
    {
        int shortestDistance = 0;
   
        //  initialization - heap + Hashtable data structure
        // creating a hashtable to know which vertices are yet to be explored and their shortest distance from source
        Hashtable<String, Integer> distanceFromSource = new Hashtable<>();
        // creating the priority queue
        PriorityQueue<NodeAndDistance> nonFinalizedVertices = new PriorityQueue<NodeAndDistance>(graph.size(), new Comparator<NodeAndDistance>(){
            @Override
            public int compare(NodeAndDistance d1, NodeAndDistance d2)
            {
                return d1.distance - d2.distance;
            }
        });
        for(String key : graph.keySet())
        {
            NodeAndDistance node = null;
            if(key.equals(source))
                node = new NodeAndDistance(key, 0);
            else
                node = new NodeAndDistance(key, Integer.MAX_VALUE);
            
            nonFinalizedVertices.add(node);
            distanceFromSource.put(key, node.distance);
        }

        // updating distances
        NodeAndDistance currentVertex = null;
        // repeating for a maximum of all vertices, because dijkstra is single source - all vertices shortest path
        for(int i = 0;i<graph.size();i++)
        {
            currentVertex = nonFinalizedVertices.poll();
            shortestDistance = currentVertex.distance;
            
            // for each neighbor of currentVertex, reduce the distance if needed
            for( NodeAndDistance neighbor : graph.get(currentVertex))
            {
                if(nonFinalizedVertices.contains(neighbor) && distanceFromSource.get(currentVertex) + neighbor.distance < distanceFromSource.get(neighbor.node))
                {
                    distanceFromSource.put(neighbor.node, distanceFromSource.get(currentVertex) + neighbor.distance);
                    nonFinalizedVertices.remove(neighbor);
                    nonFinalizedVertices.add(new NodeAndDistance(neighbor.node, distanceFromSource.get(currentVertex) + neighbor.distance));
                }
            }
        }
        
        return shortestDistance;
    }
    
    public void addEdge(String from, String to, int dist, boolean undirected)
    {
        if(!graph.containsKey(from))
            graph.put(from, new LinkedList<>());
        graph.get(from).add(new NodeAndDistance(to, dist));
        
        if(undirected)
        {
            if(!graph.containsKey(to))
                graph.put(to, new LinkedList<>());
            graph.get(to).add(new NodeAndDistance(from, dist));
        }
    }
}

class NodeAndDistance
{
    String node;
    int distance;
    
    public NodeAndDistance( String node, int distance ) {
        this.node = node;
        this.distance = distance;        
    }
}
