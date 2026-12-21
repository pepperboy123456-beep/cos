/*
 * PracticeIterative.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.topologicalsort.basics.rev1;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;

/**
 * @author aftabhassan
 *
 */
public class PracticeKahn {
    public static void main(String[] args) {
        
        int[][] edges = { {0,1}, {1,2} };
        
        PracticeKahn obj = new PracticeKahn();
        System.out.println(obj.topologicalSort(edges));
    }
    
    /*
     * Remember : outDegreeTable always remains the same
     *            inDegreeTable is what keeps decreasing
     *            
     * true signifies that it is a valid DAG
     * false signifies it has cycles           
     */
    public boolean topologicalSort(int[][] edges)
    {
        if(edges == null || edges.length == 0)
            return false;
        
        Hashtable<Integer, Integer> inDegreeTable = new Hashtable<>();
        Hashtable<Integer, ArrayList<Integer>> outDegreeTable = new Hashtable<>();
        
        /*
         * Without this, the nodes that have an indegree of zero in the given initial state, will not be added
         * to hashtable.
         * 
         * In the diagram below, without this step, the indegree of 0 will not be recorded as zero, and
         * so the process would never start
         *         0
         *       / | \
         *      1  2  3
         *      
         * This is not needed in a normal graph representation, which is basically a hashtable of nodes
         * and it's neighbors     
         */
        for(int i = 0;i<edges.length;i++)
        {
            inDegreeTable.put(edges[i][0], 0);
        }
        
        for(int i = 0;i<edges.length;i++)
        {
            for(int j = 0;j<edges[0].length;j++)
            {
                inDegreeTable.put(edges[i][1], inDegreeTable.getOrDefault(edges[i][1], 0)+1);
                
                ArrayList<Integer> neighbors = outDegreeTable.getOrDefault(edges[i][0], new ArrayList<Integer>());
                neighbors.add(edges[i][1]);
                outDegreeTable.put(edges[i][0], neighbors);
            }
        }
                      
        Queue<Integer> toDo = new LinkedList<>();
        for(Integer key : inDegreeTable.keySet())
        {
            if(inDegreeTable.get(key) == 0)
                toDo.add(key);
        }
        
        while(toDo.size() > 0)
        {
            int node = toDo.poll();
            System.out.print(node + " ");
            
            if(outDegreeTable.get(node) == null)
                continue;
            
            for(Integer neighbor : outDegreeTable.get(node))
            {
                inDegreeTable.put(neighbor, inDegreeTable.get(neighbor)-1);                
                if(inDegreeTable.get(neighbor) == 0)
                    toDo.add(neighbor);
            }                
        }
        
        for(Integer key : inDegreeTable.keySet())
        {
            if(inDegreeTable.get(key) != 0)
                return false;
        }
        return true;
    }
}
