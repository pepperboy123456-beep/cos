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
package graphs.graphtraversals;

public class GraphDriver
{
    Graph g;
    
    public GraphDriver() {
        g = new Graph();
    }
    
    public static void main(String[] args) {
        GraphDriver obj = new GraphDriver();
        
//      int[][] edges = { {0,1},{0,2},{1,3},{2,4},{2,5},{2,6} };
//      int[][] edges = { {2,1}, {0,1} };
//      int[][] edges = { {0,2}, {1,2}, {2,3}, {1,4}, {3,5}, {3,6}, {4,6}, {6,7} };
//        int[][] edges = { {2,3}, {2,0}, {0,3}, {3,1}, {0,1}, {3,4}, {0,5}, {5,4}, {4,2} };
//        int[][] edges = { {0,1}, {1,2}, {2,3}, {0,4},{4,5},{5,6}, {3,6}, {0,6} };
        int[][] edges = { {0,1}, {0,2}, {0,3}, {1,4}, {2,4}, {3,4} };
//        int[][] edges = { {0,1}, {1, 3}, {1, 4}, {1, 5}, {3, 9}, {0, 2},{2, 6},{2, 7},{2, 8}, {6, 10},{7, 11},{8, 12},{10, 13},{13, 14},{14, 15}};
   
        obj.test( edges );
    }
    
    public void test( int[][] edges )
    {
        g.constructGraph(edges);
        
//        System.out.print("bfs : ");
//        g.bfs();
//        System.out.println("");
//        
//        System.out.print("bfs from node 0 : ");
//        g.bfs(g.nodes.get(0), new HashSet<>());
//        System.out.println("");
//        System.out.println("done");
//        
//        System.out.print("dfsRecursive : ");
//        g.dfsRecursive();
//        System.out.println("");
//        
//        System.out.print("dfsRecursive starting at 0 : ");
//        g.dfsRecursive(g.nodes.get(0), new HashSet<>());
//        System.out.println("");
//        
//        System.out.print("dfsIterative : ");
//        g.dfsIterative();
//        System.out.println("");
//        
//        System.out.print("dfsIterative starting at 0 : ");
//        g.dfsIterative(g.nodes.get(0), new HashSet<>());
//        System.out.println("");
//        
//        System.out.print("topologicalDfs : ");
//        Stack<GraphNode> output = g.topologicalDfs();
//        while(output.size() > 0)
//            System.out.print(output.pop() + " ");
//        System.out.println("");
//        
//        System.out.print("topologicalDfs starting at 2 : ");
//        Stack<GraphNode> output1 = g.topologicalDfs(g.nodes.get(2), new HashSet<>(), new Stack<>());
//        while(output1.size() > 0)
//            System.out.print(output1.pop() + " ");
//        System.out.println("");
    
//        System.out.print("topologicalKahnMaintainingInDegreeAndOutDegree : ");
//        g.topologicalKahnMaintainingInDegreeAndOutDegree(edges);
//        System.out.println("");
        
//        System.out.print("Detect Euler in Undirected Graph : ");
//        constructEulerianInputForUndirectedGraph();
//        System.out.println("");
//        
//        System.out.print("Detect Euler in Directed Graph : ");
//        constructEulerianInputForDirectedGraph();
//        System.out.println("");
//        
        System.out.print("Hierholzer algorithm for DirectedGraph : ");
        constructInputAndPerformHierHolzerDirectedGraph();
        System.out.println("");
//        
//        System.out.print("Min hops between nodes : ");
//        System.out.println(g.minHopsBetweenNodes(g.findNode(0), g.findNode(3)));
//        System.out.println("");
//        
//        System.out.print("Min hops between nodes using searchDoubleEndedBfs : ");
//        System.out.println(g.searchDoubleEndedBfs(g.findNode(0), g.findNode(3)));
//        System.out.println("");
     
        System.out.println("done");
    }
    
    public void constructInputAndPerformHierHolzerDirectedGraph()
    {
//        int[][] edges = { {6,9}, {9,1}, {1,6}, {1,2}, {2,8}, {8,1}, {2,3}, {3,4}, {4,2}, {8,5}, {5,7}, {7,8} };//Graph2
        int[][] edges = { {1,2}, {1,3}, {0,1}, {3,4}, {4,1}, {2,0} };//Graph3
//        int[][] edges = { {5,0}, {4,5}, {2,0}, {0,6}, {6,4}, {3,4}, {0,1}, {4,2}, {2,3}, {1,2} };//Graph1
        g.hierHolzerDirectedGraph(edges);
    }
    
    public void constructEulerianInputForUndirectedGraph()
    {
        /*
         * First let's see the conditions for an undirected graph:

            An undirected graph has an eulerian circuit if and only if it is 
            connected and each vertex has an even degree 
            (degree is the number of edges that are adjacent to that vertex).
            
            An undirected graph has an eulerian path if and only if it is connected 
            and all vertices except 2 have even degree. 
            One of those 2 vertices that have an odd degree must be the start vertex, 
            and the other one must be the end vertex.
         */
//        int[][] edges = { {1,0},{0,2},{2,1},{0,3},{3,4},{0,1},{2,0},{1,2},{3,0},{4,3} };
//        int[][] edges = { {1,0},{0,2},{2,1},{0,3},{3,4},{4,0},{0,1},{2,0},{1,2},{3,0},{4,3},{0,4} };
//        int[][] edges = { {1,0},{0,2},{2,1},{0,3},{3,4},{1,3},{0,1},{2,0},{1,2},{3,0},{4,3},{3,1} };
//        int[][] edges = { {1,0},{0,2},{2,1},{0,1},{2,0},{1,2} };
        int[][] edges = { };
        String type = g.detectEulerianInUndirectedGraph(edges);
        System.out.print(type);
    }
    
    public void constructEulerianInputForDirectedGraph()
    {
        /*
         *  For a directed graph we have:
         *  
            A directed graph has an eulerian circuit if and only if it is connected 
            and each vertex has the same in-degree as out-degree.
            
            A directed graph has an eulerian path if and only if it is connected 
            and each vertex except 2 have the same in-degree as out-degree, 
            and one of those 2 vertices has out-degree with one greater than in-degree 
            (this is the start vertex), and the other vertex has in-degree with one greater than out-degree
            (this is the end vertex).
         */
        
        String type = "Aftab : Needs implementation!";
        System.out.print(type);
    }
}
