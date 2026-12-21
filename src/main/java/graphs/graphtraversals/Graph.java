/*
 * Tree.java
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

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class Graph {

    public Hashtable<Integer, GraphNode> nodes;
    // Ideally, it should be public Hashtable<GraphNode, HashSet<GraphNode>> nodes;
    
    public Graph() {
        nodes = new Hashtable<>();
    }
    
    public void addEdge( int from, int to )
    {
        GraphNode source = nodes.get(from);
        if(source == null)
        {
            source = new GraphNode(from);
            nodes.put(from, source);
        }
                 
        GraphNode destination = nodes.get(to);
        if(destination == null)
        {
            destination = new GraphNode(to);
            nodes.put(to, destination);
        }
             
        source.neighbors.add(destination);
    }
    
    public void constructGraph( int[][] edges )
    {        
        for(int i = 0;i<edges.length;i++)
        {
            addEdge(edges[i][0], edges[i][1]);
        }             
    }
    
    /* 1. bfs 
     * 1.1 Normal bfs using Queue
     * 1.2 bfs using 2 Queues
     * 1.3 Double ended bfs
     * 
     * Before you put into queue, check if it's visited, and if not, mark it as visited, and put in queue
     * https://github.com/mission-peace/interview/blob/68f97392c6f6e14e2c08860684ed605a1a5e7e72/src/com/interview/graph/GraphTraversal.java
     * If you blindly put in queue, and made it visited only upon polling, it wouldn't work for a graph like,
     *             0
     *          /  |  \ 
     *         1   2   3
     *          \  |  /
     *             4  
     *  toDo : 0
     *  toDo : 1 2 3
     *  toDo : 4 4 4           
     * */
    /* 1.1 Normal bfs using Queue */
    public void bfs()
    {
        Set<Integer> nodeKeys = nodes.keySet();
        Set<GraphNode> visited = new HashSet<>();
        for(int i = 0 ;i<nodeKeys.size();i++)
        {
            if(!visited.contains(nodes.get(i)))
            {
                bfs(nodes.get(i), visited);
            }
                
        }
    }
    public void bfs( GraphNode node, Set<GraphNode> visited )
    {
        Queue<GraphNode> toDo = new LinkedList<>();     
        toDo.add(node);
        visited.add(node);// putting here, and putting in the line before the driver call, basically, 
                          // bfs(nodes.get(i), visited); is the same, because it's the same node, that is
                          // just transferred over. I have this abstraction, cuz I have a separate method
                          // that takes care of this. But, tushar roy does not, so for him he does it as soon
                          // as he starts off.
        
        while(toDo.size() > 0)
        {
            GraphNode current = toDo.poll();
            System.out.print(current.val + " ");
            
            for(int i = 0;i<current.neighbors.size();i++)
            {
                if(!visited.contains(current.neighbors.get(i)))
                {
                    visited.add(current.neighbors.get(i));
                    toDo.add(current.neighbors.get(i));
                }
            }
        }
    }
    /* 1.2. BFS using 2 queues */
    public int minHopsBetweenNodes(GraphNode node1, GraphNode node2)
    {
        Queue<GraphNode> parentQueue = new LinkedList<>();
        Queue<GraphNode> childQueue = new LinkedList<>();
        Queue<GraphNode> visited = new LinkedList<>();
        
        parentQueue.add(node1);
        visited.add(node1);
        
        int count = 0;
        while(parentQueue.size() > 0)
        {            
            while(parentQueue.size() > 0)
            {
                GraphNode node = parentQueue.poll();
                
                if(node == node2)
                    return count;
                
                for(int i = 0;i<node.neighbors.size();i++)
                {
                    GraphNode neighbor = node.neighbors.get(i);
                    if(!visited.contains(neighbor))
                    {
                        visited.add(neighbor);
                        childQueue.add(neighbor);
                    }
                        
                }
            }
            
            parentQueue.addAll(childQueue);
            childQueue.clear();
            count++;
        }
        
        return -1;
    }
    public GraphNode findNode( int val )
    {
        Set<Integer> graphNodeKeys = nodes.keySet();
        for(Integer i : graphNodeKeys)
        {
            if(nodes.get(i).val == val )
                return nodes.get(i);
        }
        return null;    
    }
    /* 1.3 Double ended bfs
     * http://stackoverflow.com/questions/10995699/how-do-you-use-a-bidirectional-bfs-to-find-the-shortest-path
     * https://discuss.leetcode.com/topic/10372/share-my-two-end-bfs-in-c-80ms
     * 
     * 1.3.1 Double ended bfs - doing both simultaneously
     * Here, you need headVisited as well as tailVisited, because you want to know if the tailSet contains neighbor.
     */
    public int minHopsDoubleEndedBfs( GraphNode node1, GraphNode node2 )
    {
        Queue<GraphNode> headParentQueue = new LinkedList<>();
        Queue<GraphNode> headChildQueue = new LinkedList<>();
        Set<GraphNode> headVisited = new HashSet<>();
        Queue<GraphNode> tailParentQueue = new LinkedList<>();
        Queue<GraphNode> tailChildQueue = new LinkedList<>();
        Set<GraphNode> tailVisited = new HashSet<>();
        int count = 0;
        
        headParentQueue.add(node1);
        tailParentQueue.add(node2);
        
        while(headParentQueue.size() > 0 || tailParentQueue.size() > 0 )
        {
            while(headParentQueue.size() > 0 )
            {
                GraphNode currHead = headParentQueue.poll();
                for(int i = 0;i<currHead.neighbors.size();i++)
                {
                    GraphNode currHeadNeighbor = currHead.neighbors.get(i);
                    if(tailVisited.contains(currHeadNeighbor))
                        return count;
                    
                    if(!headVisited.contains(currHeadNeighbor))
                    {
                        headVisited.add(currHeadNeighbor);
                        headChildQueue.add(currHeadNeighbor);
                    }
                }
            }
            headParentQueue.addAll(headChildQueue);
            headChildQueue.clear();
            count++;
            
            while(tailParentQueue.size() > 0 )
            {
                GraphNode currTail = tailParentQueue.poll();
                for(int i = 0;i<currTail.neighbors.size();i++)
                {
                    GraphNode currTailNeighbor = currTail.neighbors.get(i);
                    if(headVisited.contains(currTailNeighbor))
                        return count;
                    
                    if(!tailVisited.contains(currTailNeighbor))
                    {
                        tailVisited.add(currTailNeighbor);
                        tailChildQueue.add(currTailNeighbor);
                    }
                }
            }
            tailParentQueue.addAll(tailChildQueue);
            tailParentQueue.clear();
            count++;
        }
        
        return -1;
    }
    /* 1.3.2 Double ended bfs - exploring neighbors of only the smaller one 
     * http://stackoverflow.com/questions/43580579/two-sided-bfs-correctness
     * */
    public int searchDoubleEndedBfs( GraphNode node1, GraphNode node2 )
    {
        Queue<GraphNode> headQueue = new LinkedList<>();
        Set<GraphNode> visited = new HashSet<>();
        Queue<GraphNode> tailQueue = new LinkedList<>();
        Queue<GraphNode> childQueue = new LinkedList<>();
        int count = 0;
        
        headQueue.add(node1);
        visited.add(node1);
        tailQueue.add(node2);
        visited.add(node2);
        
        while(headQueue.size() > 0 && tailQueue.size() > 0)
        {
            if(headQueue.size() > tailQueue.size())
            {
                Queue<GraphNode> temp = new LinkedList<>();
                temp = headQueue;
                headQueue = tailQueue;
                tailQueue = temp;
            }
            
            GraphNode node = headQueue.poll();
            for(int i = 0;i<node.neighbors.size();i++)
            {
                GraphNode neighbor = node.neighbors.get(i);
                
                if(tailQueue.contains(neighbor))
                    return count+1;
                
                if(!visited.contains(neighbor))
                {
                    childQueue.add(neighbor);
                    visited.add(neighbor);
                }
            }
            
            headQueue.addAll(childQueue);
            childQueue.clear();
            count++;
        }
        
        return -1;
    }
    /* 1.4 bfs revisit - just putting it here cuz it's clean */
//  public void bfs()
//  {
//      HashSet<GraphNode> visited = new HashSet<>();
//      for(Integer node : g.nodes.keySet())
//      {
//          if(!visited.contains(node))
//          {
//              visited.add(g.nodes.get(node));
//              bfsHelper(g.nodes.get(node), visited);
//          }
//      }
//  }
//  public void bfsHelper( GraphNode node, HashSet<GraphNode> visited )
//  {
//      Queue<GraphNode> toDo = new LinkedList<>();
//      toDo.add(node);
//      
//      while(toDo.size() > 0)
//      {
//          GraphNode current = toDo.poll();
//          System.out.println(current + " ");
//          for(int i = 0;i<current.neighbors.size();i++)
//          {
//              if(!visited.contains(current.neighbors.get(i)))
//              {
//                  toDo.add(current.neighbors.get(i));
//                  visited.add(current.neighbors.get(i));
//              }
//          }
//      }
//  }
    
    /* 2. dfs
     * 
     * In recursive - dfs or topologicalDfs,
     * either follow pattern 1, pattern 2 or pattern 3 
     * 
     * */
    public void dfsRecursive()
    {
        Set<Integer> nodeKeys = nodes.keySet();
        Set<GraphNode> visited = new HashSet<>();
        for(int i : nodeKeys)
        {
            if(!visited.contains(nodes.get(i)))
                dfsRecursive(nodes.get(i), visited);
        }
    }
    public void dfsRecursive( GraphNode node, Set<GraphNode> visited )
    {
        //pattern 1
        System.out.print(node.val + " ");
        visited.add(node);
        for(int i = 0;i<node.neighbors.size();i++)
        {
            if(!visited.contains(node.neighbors.get(i)))
                dfsRecursive(node.neighbors.get(i), visited);
        }
            
        //pattern 2
//        if(visited.contains(node))
//            return;
//        
//        visited.add(node);
//        System.out.print(node.val + " ");
//        for(int i = 0;i<node.neighbors.size();i++)
//            dfsRecursive(node.neighbors.get(i), visited);
        
        //pattern 3
//        if(!visited.contains(node))
//        {
//            System.out.print(node.val + " ");
//            visited.add(node);
//            for(int i = 0;i<node.neighbors.size();i++)
//                dfsRecursive(node.neighbors.get(i), visited);
//        } 
    }
    
    public void dfsIterative()
    {
        Set<Integer> nodeKeys = nodes.keySet();
        Set<GraphNode> visited = new HashSet<>();
        for(int i : nodeKeys)
        {
            if(!visited.contains(nodes.get(i)))
            {
                dfsIterative(nodes.get(i), visited);
            }  
        }
    }
    public void dfsIterative(GraphNode node, Set<GraphNode> visited)
    {
        Stack<GraphNode> toDo = new Stack<>();
        toDo.add(node);
        visited.add(node);
        
        while(toDo.size() > 0)
        {
            GraphNode current = toDo.pop();
            System.out.print(current.val + " ");
            
            for(int i = 0;i<current.neighbors.size();i++)
            {
                if(!visited.contains(current.neighbors.get(i)))
                {
                    visited.add(current.neighbors.get(i));//In DFS, setting here, and setting say, upon polling is the same cuz right after inserting, you go to that node, in a depth first manner
                    toDo.push(current.neighbors.get(i));
                }
            }
        }
    }
    
    /* 3. topological traversal
     * 
     * DFS
     * Tushar Roy : https://www.youtube.com/watch?v=ddTC4Zovtbc
     * GFG : https://www.youtube.com/watch?v=Q9PIxaNGnig 
     * 
     * Kahn
     * iDeserve : https://www.youtube.com/watch?v=71eHuQvSwc0
     * 
     * */
    public Stack<GraphNode> topologicalDfs()
    {
        Set<GraphNode> visited = new HashSet<>();
        Stack<GraphNode> reverseOutput = new Stack<>();
        
        Set<Integer> nodeKeys = nodes.keySet();
        for(int i : nodeKeys)
        {
            if(!visited.contains(nodes.get(i)))
                topologicalDfs(nodes.get(i), visited, reverseOutput);       
        }
        return reverseOutput;
    }
    public Stack<GraphNode> topologicalDfs( GraphNode node, Set<GraphNode> visited, Stack<GraphNode> reverseOutput )
    {
        for(int i = 0;i<node.neighbors.size();i++)
        {
            if(!visited.contains(node.neighbors.get(i)))
                topologicalDfs(node.neighbors.get(i), visited, reverseOutput);
        }
        
        visited.add(node);
        reverseOutput.push(node);
        return reverseOutput;
    }
    
    /* Aftab : Bad Implementation
     * This works even without having a step to initialize all the possible nodes in the int[][] edges
     * because we assume that the names of the nodes are sequential, ie 0,1,2,3,4
     * But if there was one node {67,100}, this would break
     */
    public void topologicalKahnMaintainingInDegreeAndOutDegree( int[][] edges )
    {
        /* filling the indegree and outdegree matrix */
        Hashtable<Integer, Integer> indegreeList = new Hashtable<>();
        Hashtable<Integer, ArrayList<Integer>> adjOutdegreeList = new Hashtable<>();
        for(int i = 0;i<edges.length;i++)
        {
            indegreeList.put(edges[i][1], indegreeList.getOrDefault(edges[i][1], 0) + 1);
            
            ArrayList<Integer> neighbors = adjOutdegreeList.getOrDefault(edges[i][0], new ArrayList<>());
            neighbors.add(edges[i][1]);
            adjOutdegreeList.put(edges[i][0], neighbors);
        }
        
        /* getting the 0 indegree vertices */
        Queue<Integer> toDo = new LinkedList<>();
        Set<Integer> keys = indegreeList.keySet();
        for(int key = 0;key < keys.size();key++)
        {
            if(indegreeList.get(key) == null)
                toDo.add(key);
        }
        
        /* 
         *  1. For each 0 indegree vertex, removing the edge it shares with each of it's neighbors
         *  2. seeing if we have new 0 indegree vertices and adding to Queue if there is
         *  3. Repeat
         *  */
        while(toDo.size() > 0)  
        {
            int vertex = toDo.poll();
            System.out.print( vertex + " ");
            for(int i = 0;adjOutdegreeList.get(vertex)!=null&&i<adjOutdegreeList.get(vertex).size();i++)
            {
                int neighbor = adjOutdegreeList.get(vertex).get(i);
                indegreeList.put(neighbor, indegreeList.get(neighbor)-1);
                
                if(indegreeList.get(neighbor) == 0)
                    toDo.add(neighbor);
            }
        }
    }
    
    /* 4. Eulerian */
    public String detectEulerianInUndirectedGraph( int[][] edges  )
    {
        /* filling the indegree and outdegree matrix */
        Hashtable<Integer, ArrayList<Integer>> inOutdegreeTable = new Hashtable<>();
        
        for(int i = 0;i<edges.length;i++)
        {            
            ArrayList<Integer> neighbors = inOutdegreeTable.getOrDefault(edges[i][0], new ArrayList<>());
            neighbors.add(edges[i][1]);
            inOutdegreeTable.put(edges[i][0], neighbors);
        }
        
        int odd = 0;
        Set<Integer> keys = inOutdegreeTable.keySet();
        for(int key : keys)
        {
            if(inOutdegreeTable.get(key).size()%2 == 1)
                odd++;
        }
        
        if(odd == 0)
            return "Eulerian cycle";
        else if(odd == 2)
            return "Eulerian path";
        else
            return "Not an Eulerian graph";
    }
    
    // Hierholzer algorithm for
    // 1. Eulerian cycle      in       Directed graph
    // 2. Eulerian path                UnDirected graph
    public void hierHolzerDirectedGraph( int[][] edges )
    {
        Hashtable<Integer, ArrayList<Integer>> adjList = new Hashtable<>();
        for(int i = 0;i<edges.length;i++)
        {
            ArrayList<Integer> adjListHere = adjList.get(edges[i][0]);
            if(adjListHere == null)
                adjListHere = new ArrayList<>();
            
            adjListHere.add(edges[i][1]);
            adjList.put(edges[i][0], adjListHere );
        }
        
        int start = computeStartIndex(adjList);
        Stack<Integer> stack = new Stack<>();// stack here for recursing back
        Stack<Integer> path = new Stack<>();// stack here, because the output would be in reverse order
        if(adjList.get(start).size() > 0)
        {
            stack.push(start);
            
            while(stack.size() > 0)
            {
                int current = stack.peek();
                if(adjList.get(current).size() == 0)
                {
                    path.push(current);
                    stack.pop();
                }
                else
                    stack.push(adjList.get(current).remove(0));
            }
        }
        
        while(path.size() > 0)
            System.out.print(path.pop() + " ");
        System.out.println("");
    }
    public int computeStartIndex( Hashtable<Integer, ArrayList<Integer>> adjList)
    {
        return 1;
    }
    
    // Practice hierholzer
    // Hierholzer algorithm for
    // 1. Eulerian cycle      in       Directed graph
    // 2. Eulerian path                UnDirected graph
    public void practicehierHolzerDirectedGraph( int[][] edges )
    {
        Hashtable<Integer, HashSet<Integer>> outDegreeTable = new Hashtable<>();
        for(int i = 0;i<edges.length;i++)
        {
            HashSet<Integer> neighbors = outDegreeTable.getOrDefault(edges[i][0], new HashSet<>());
            neighbors.add(edges[i][1]);
            outDegreeTable.put(edges[i][0], neighbors);
        }
        
        int startIndex = 1;
        Stack<Integer> toDo = new Stack<>();
        toDo.add(startIndex);
        Stack<Integer> output = new Stack<>();
        while(toDo.size() > 0)
        {
            Integer element = toDo.peek();
            HashSet<Integer> neighbors = outDegreeTable.get(element);
            if(neighbors != null)
            {
                for(Integer neighbor : neighbors)
                {
                    toDo.push(neighbor);
                    neighbors.remove(neighbor);
                }
            }
            
            if(neighbors==null || neighbors.size() == 0)
            {
                output.add(toDo.pop());
            }
        }
    }
}
