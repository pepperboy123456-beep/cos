/*
 * GFGCopied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.clonegraph_lc133.rev1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class GFGCopied {
    
    public static void main(String[] args) {
        
        GFGCopied obj = new GFGCopied();
        
        GraphNode node0 = new GraphNode(0);
        GraphNode node1 = new GraphNode(1);

        node0.neighbors.add(node1);
        node1.neighbors.add(node0);
        
        GraphNode clonedNode = obj.cloneGraph(node0); 
        obj.bfs( clonedNode );
    }
    
    // A method which clones the graph and
    // returns the reference of new cloned source node
    public GraphNode cloneGraph(GraphNode source)
    {
        if(source == null)
            return null;    

        Queue<GraphNode> q = new LinkedList<GraphNode>();
        q.add(source);
 
        // An HashMap to keep track of all the
        // nodes which have already been created
        HashMap<GraphNode,GraphNode> hm =
                        new HashMap<GraphNode,GraphNode>();
 
        //Put the node into the HashMap
        hm.put(source,new GraphNode(source.label));
 
        while (!q.isEmpty())
        {
            // Get the front node from the queue
            // and then visit all its neighbors
            GraphNode u = q.poll();
 
            // Get corresponding Cloned Graph Node
            GraphNode cloneNodeU = hm.get(u);
            if (u.neighbors != null)
            {
                List<GraphNode> v = u.neighbors;
                for (GraphNode graphNode : v)
                {
                    // Get the corresponding cloned node
                    // If the node is not cloned then we will
                    // simply get a null
                    GraphNode cloneNodeG = hm.get(graphNode);
 
                    // Check if this node has already been created
                    if (cloneNodeG == null)
                    {
                        q.add(graphNode);
 
                        // If not then create a new Node and
                        // put into the HashMap
                        cloneNodeG = new GraphNode(graphNode.label);
                        hm.put(graphNode,cloneNodeG);
                    }
 
                    // add the 'cloneNodeG' to neighbour
                    // vector of the cloneNodeG
                    cloneNodeU.neighbors.add(cloneNodeG);
                }
            }
        }
 
        // Return the reference of cloned source Node
        return hm.get(source);
    }
    
    public void bfs( GraphNode node )
    {
        HashSet<GraphNode> visited = new HashSet<>();
        Queue<GraphNode> toDo = new LinkedList<>();
        toDo.add(node);
        visited.add(node);
        
        while(toDo.size() > 0)
        {
            GraphNode current = toDo.poll();
            System.out.println(current);
            
            for(int i = 0;i<current.neighbors.size();i++)
            {
                GraphNode neighbor = current.neighbors.get(i);
                if(!visited.contains(neighbor))
                {
                    visited.add(neighbor);
                    toDo.add(neighbor);
                }
            }
            
        }
    }
}

class GraphNode {
    int label;
    List<GraphNode> neighbors;
    
    public GraphNode(int x) 
    { 
        label = x; neighbors = new ArrayList<GraphNode>(); 
    }
    
    @Override
    public String toString()
    {
        return String.valueOf(label);
    }
}
