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
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;

public class PracticeTopologicalSort
{
    public static void main(String[] args) {
        PracticeTopologicalSort obj = new PracticeTopologicalSort();
        
        int numCourses = 3;
//        int[][] prerequisites = {{6,27},{83,9},{10,95},{48,67},{5,71},{18,72},{7,10},{92,4},{68,84},{6,41},{82,41},{18,54},{0,2},{1,2},{8,65},{47,85},{39,51},{13,78},{77,50},{70,56},{5,61},{26,56},{18,19},{35,49},{79,53},{40,22},{8,19},{60,56},{48,50},{20,70},{35,12},{99,85},{12,75},{2,36},{36,22},{21,15},{98,1},{34,94},{25,41},{65,17},{1,56},{43,96},{74,57},{19,62},{62,78},{50,86},{46,22},{10,13},{47,18},{20,66},{83,66},{51,47},{23,66},{87,42},{25,81},{60,81},{25,93},{35,89},{65,92},{87,39},{12,43},{75,73},{28,96},{47,55},{18,11},{29,58},{78,61},{62,75},{60,77},{13,46},{97,92},{4,64},{91,47},{58,66},{72,74},{28,17},{29,98},{53,66},{37,5},{38,12},{44,98},{24,31},{68,23},{86,52},{79,49},{32,25},{90,18},{16,57},{60,74},{81,73},{26,10},{54,26},{57,58},{46,47},{66,54},{52,25},{62,91},{6,72},{81,72},{50,35},{59,87},{21,3},{4,92},{70,12},{48,4},{9,23},{52,55},{43,59},{49,26},{25,90},{52,0},{55,8},{7,23},{97,41},{0,40},{69,47},{73,68},{10,6},{47,9},{64,24},{95,93},{79,66},{77,21},{80,69},{85,5},{24,48},{74,31},{80,76},{81,27},{71,94},{47,82},{3,24},{66,61},{52,13},{18,38},{1,35},{32,78},{7,58},{26,58},{64,47},{60,6},{62,5},{5,22},{60,54},{49,40},{11,56},{19,85},{65,58},{88,44},{86,58}};
//        int[][] prerequisites = {{1,0},{4,3},{3,4},{3,2},{2,1},{4,0}};
//        int[][] prerequisites = {{0,1}, {1,2}, {0,2}};
        int[][] prerequisites = {{0,1}, {1,0}};
        
        System.out.println(obj.canFinish(numCourses, prerequisites));
    }
    
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        
        Hashtable<Integer, ArrayList<Integer>> inDegreeGraph = new Hashtable<>();
        Hashtable<Integer, ArrayList<Integer>> outDegreeGraph = new Hashtable<>();
        // needed because, say a node has no prerequisites, that still needs to be added to toDo
        // toDo, for initialization, adds only those nodes from inDegreeGraph which have an indegre of 0
        // so it is missing in inDegreeGraph, it will never get added
        // although it is ready for processing, since it does not have any node that it is depending on
        for(int i = 0;i<numCourses;i++)
        {
            inDegreeGraph.put(i, new ArrayList<>());
            outDegreeGraph.put(i, new ArrayList<>());
        }
        for(int i = 0;i<prerequisites.length;i++)
        {
            int source = prerequisites[i][0];
            int dest = prerequisites[i][1];
            
            ArrayList<Integer> outGoingNeighbors = outDegreeGraph.getOrDefault(source, new ArrayList<>());
            outGoingNeighbors.add(dest);
            outDegreeGraph.put(source, outGoingNeighbors);
            
            ArrayList<Integer> inComingNeighbors = inDegreeGraph.getOrDefault(dest, new ArrayList<>());
            inComingNeighbors.add(source);
            inDegreeGraph.put(dest, inComingNeighbors);                        
        }
        
        Queue<Integer> toDo = new LinkedList<>();
        for(Integer node : inDegreeGraph.keySet())
        {
            if(inDegreeGraph.get(node).size() == 0)
            {
                toDo.add(node);
            }
        }
        int visited = 0;
        while(toDo.size() > 0)
        {
            visited++;
            Integer current = toDo.poll();
            for(Integer neighbor : outDegreeGraph.get(current))
            {
                inDegreeGraph.get(neighbor).remove(current);
                
                if(inDegreeGraph.get(neighbor).size() == 0)
                    toDo.add(neighbor);
            }
        }
                       
        return (visited == numCourses);
    }
}
