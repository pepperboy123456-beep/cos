/*
 * TopologicalSort.java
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
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/*
 * http://www.geeksforgeeks.org/topological-sorting-indegree-based-solution/
 */

class GFGKahn
{
    public static void main(String args[])
    {
       // Create a GGraph given in the above diagram
       GGGraph g=new GGGraph(6);
       g.addEdge(5, 2);
       g.addEdge(5, 0);
       g.addEdge(4, 0);
       g.addEdge(4, 1);
       g.addEdge(2, 3);
       g.addEdge(3, 1);
       System.out.println("Following is a Topological Sort");
       g.topologicalSort();
    
    }
}

class GGGraph
{
    int v;
    
    List<Integer>[] adj;
    int[] indegree;

    public GGGraph( int v ) {
        adj = new ArrayList[v];
        for(int i = 0;i<v;i++)
            adj[i] = new ArrayList<Integer>();
        indegree = new int[v];
        this.v = v;
    }
    
    public void addEdge( int u, int v )
    {
        adj[u].add(v);
        indegree[v]++;
    }
    
    public void topologicalSort()
    {
        Queue<Integer> toDo = new LinkedList<>();
        for(int i = 0;i<v;i++)
        {
            if(indegree[i] == 0)
            {
                toDo.add(i);
            }
        }
        
        int count = 0;
        Queue<Integer> output = new LinkedList<>();
        while(toDo.size() > 0)
        {
            int u = toDo.poll();
            output.add(u);
            
            for(int i = 0;i<adj[u].size();i++)
            {
                indegree[adj[u].get(i)]--;
                
                if(indegree[adj[u].get(i)] == 0)
                    toDo.add(adj[u].get(i));
            }
            count++;
        }
        
        if(count != v)
        {
            System.out.println("There exists a cycle in the GGraph");
            return ;
        }
        else
        {
            System.out.println(output);
        }
    }
}

