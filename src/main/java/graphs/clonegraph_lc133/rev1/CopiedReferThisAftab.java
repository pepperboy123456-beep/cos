/*
 * Aftab.java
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

import java.util.HashMap;
import java.util.LinkedList;

import graphs.clonegraph_lc133.rev1.Practice.UndirectedGraphNode;


/**
 * @author aftabhassan
 *
 */
/**
 * Definition for undirected graph.
 * class UndirectedGraphNode {
 *     int label;
 *     List<UndirectedGraphNode> neighbors;
 *     UndirectedGraphNode(int x) { label = x; neighbors = new ArrayList<UndirectedGraphNode>(); }
 * };
 */
public class CopiedReferThisAftab {
    
    public static void main(String[] args) {
        
        CopiedReferThisAftab obj = new CopiedReferThisAftab();
        
        UndirectedGraphNode node0 = new UndirectedGraphNode(0);
        UndirectedGraphNode node1 = new UndirectedGraphNode(1);
        UndirectedGraphNode node2 = new UndirectedGraphNode(2);
        
//        node0.neighbors.add(node1);
//        node1.neighbors.add(node0);
//        
//        node0.neighbors.add(node2);
//        node2.neighbors.add(node0);
//        
//        node2.neighbors.add(node1);
//        node1.neighbors.add(node2);
//        
//        node2.neighbors.add(node2);
        
        node1.neighbors.add(node1);
        
        node1.neighbors.add(node2);
        node2.neighbors.add(node1);
        
        node2.neighbors.add(node2);

        
        UndirectedGraphNode clonedNode = obj.cloneGraph(node0); 
    }
    
    public UndirectedGraphNode cloneGraph(UndirectedGraphNode node) {
        if (node == null) return null;
        
        UndirectedGraphNode newNode = new UndirectedGraphNode(node.label); //new node for return
        HashMap<Integer, UndirectedGraphNode> map = new HashMap(); //store visited nodes
        
        map.put(newNode.label, newNode); //add first node to HashMap
        
        LinkedList<UndirectedGraphNode> queue = new LinkedList(); //to store **original** nodes need to be visited
        queue.add(node); //add first **original** node to queue
        
        while (!queue.isEmpty()) { //if more nodes need to be visited
            UndirectedGraphNode n = queue.pop(); //search first node in the queue
            for (UndirectedGraphNode neighbor : n.neighbors) {
                if (!map.containsKey(neighbor.label)) { //add to map and queue if this node hasn't been searched before
                    map.put(neighbor.label, new UndirectedGraphNode(neighbor.label));
                    queue.add(neighbor);
                }
                map.get(n.label).neighbors.add(map.get(neighbor.label)); //add neighbor to new created nodes
            }
        }
        
        return newNode;
    }
}