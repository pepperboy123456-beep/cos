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
package graphs.topologicalsort.courseschedule_lc207.rev1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;

public class PracticeNoCycleDetection_TLE
{
    public static void main(String[] args) {
        PracticeNoCycleDetection_TLE obj = new PracticeNoCycleDetection_TLE();
        
        int numCourses = 2;
        int[][] prerequisites = {{0,1}, {1,0}};
//        int[][] prerequisites = {{0,1}, {1,2}};
        
        System.out.println(obj.canFinish(numCourses, prerequisites));
    }
     
    // n2 approach - from every node, see if you can find a way to reach back that node == cycle
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        
        Hashtable<Integer, ArrayList<Integer>> graph = new Hashtable<>();
        
        for(int i = 0;i<numCourses;i++)
            graph.put(i, new ArrayList<Integer>());         
        for(int i = 0;i<prerequisites.length;i++)
        {
            int source = prerequisites[i][0];
            int dest = prerequisites[i][1];
            
            ArrayList<Integer> neighbors = graph.get(source);
            neighbors.add(dest);
            graph.put(source, neighbors);
        }
        
        Queue<Integer> toDo = new LinkedList<>();
        for(Integer node : graph.keySet())
        {
            // starting from every node that is not visited
            toDo.add(node);            
            HashSet<Integer> visited = new HashSet<>();//note how the visited set is reinitialized for every node
            visited.add(node);
            
            // do bfs and see if a cycle exists
            while(toDo.size() > 0)
            {
                Integer current = toDo.poll();
                                    
                for(int i = 0;i<graph.get(current).size();i++)
                {
                    if(graph.get(current).get(i) == node)
                        return false;
                    
                    if(!visited.contains(graph.get(current).get(i)))
                    {
                        visited.add(graph.get(current).get(i));
                        toDo.add(graph.get(current).get(i));
                    }
                }
            }
        }
        
        return true;
    }
}
