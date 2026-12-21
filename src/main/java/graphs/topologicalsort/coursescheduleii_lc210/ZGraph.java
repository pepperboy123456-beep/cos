/*
 * Graph.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.topologicalsort.coursescheduleii_lc210;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * @author aftabhassan
 *
 * 1. cannot be a HashSet<Node>, 
 * because the call to make an edge would be like, addEdge("name1", "name2")
 * This has to be mapped to a Node, otherwise, if you save only Node, you will have to iterate and see,
 * which Node corresponds to "name1" and "name2"
 * 
 * 2. Node cannot be the key, because, what is given as input, should be the key
 * 
 * 3. Had the vertices of the graph, be fixed in name, such as 0,1,2, then it would've been easier, since
 * you don't need a name to Node mapping, you can instead, have an array of ArrayList
 * where a[0], a[1], a[2] corresponds to a node, and you just have to save the
 *  neighbors of 0, 1, 2 in a[0], a[1], a[2] resp
 *  Eg http://www.geeksforgeeks.org/breadth-first-traversal-for-a-graph/
 *  ArrayList<Integer>[] al = new ArrayList[10]; 
 */
class ZGraph {
    Hashtable<Integer, ZNode> nodes;
    
    public ZGraph() {
        nodes = new Hashtable<>();
    }
    
    public ArrayList<Integer> bfs( ZNode node )
    {
        ArrayList<Integer> covered = new ArrayList<>();
        Queue<ZNode> toDo = new LinkedList<>();
        toDo.add(node);
        while(toDo.size() > 0)      
        {
            ZNode current = toDo.poll();
            current.visited = true;
            covered.add(current.name);
            
            for(int i = 0;i<current.neighbors.size();i++)
            {
                ZNode neighbor = current.neighbors.get(i);
                
                if(neighbor.visited == false)
                {
                    toDo.add(neighbor);
                }
            }
        }
        
        return covered;
    }
    
    public void addEdge(int name1, int name2)
    {
        ZNode node1 = nodes.get(name1);
        ZNode node2 = nodes.get(name2);
        
        if(node1 == null)
        {
            node1 = new ZNode(name1);
            nodes.put(name1, node1);
        }
            
        
        if(node2 == null)
        {
            node2 = new ZNode(name2);
            nodes.put(name2, node2);
        }
            
        node1.neighbors.add(node2);
    }
    
    public void addVertex(int name)
    {
        if(!nodes.containsKey(name))
            nodes.put(name, new ZNode(name));
    }
    
    public void printGraph()
    {
        Set<Integer> nodeNames = nodes.keySet();
        for(int i : nodeNames)
        {
            System.out.println( i + " : " + nodes.get(i).neighbors);
        }
    }
    
    
}