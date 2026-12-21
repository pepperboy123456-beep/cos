/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.graphvalidtree_lc261.rev2;

/**
 * @author aftabhassan
 *
 * I think it's true to say that, if two nodes have a common ancestor that is not one of them,
 * then it forms a cycle.
 */
public class Practice2Alternate {
    
    public static void main(String[] args) {
        Practice2Alternate obj = new Practice2Alternate();
   
        int[][] edges =  {{0,1},{2,1},{2,0},{2,4}};
        
        System.out.println(obj.validTree(5, edges));
    }
    
    public boolean validTree(int n, int[][] edges) {
                               
//        if(edges == null || edges.length == 0 || n <= 0) // edges.length == 0 check would cause it to fail for 
        if(edges == null || n <= 0)                        // 1,[], which is expected true, but I return false
            return false;
       
        int[] parent = new int[n];
        // Makes more sense, initially every node is in a set of it's own
        for(int i = 0;i<parent.length;i++)
            parent[i] = i;
        
        for(int i = 0;i<edges.length;i++)
        {            
            int from = edges[i][0];
            int to = edges[i][1];
            
            int setFrom = findSet(parent, from);
            int setTo = findSet(parent, to);
            if(setFrom == setTo)
                return false;
//            parent[setFrom] = setTo; // works
            parent[setTo] = setFrom; // also works
//            parent[to] = from; // does not work because if you had {{0,1} and {2,1}}, at {0,1} 1's parent is 0, at {2,1} 1's parent is 2. You always to change the representative of the set to reflect the value. Otherwise, you are losing the residue from the previous learning. Instead, if you have learnt that there is a connection from Sport->Tennis, which means Tennis' set is Sport and also Racquet->Tennis, you don't want to replace Tennis' set with racquet, instead, you want to capture that Tennis' set is Racquet. Refer graphs.disjointset.rev1.PracticeDisjointSet
//            parent[from] = to; // does not work " "
        }
        
//        return true; // not yet, would fail for {{0, 1}, {2, 3}},tree cannot have multiple connected components
        return (edges.length == (n-1));
    }
    
    public int findSet(int[] parent, int node)
    {
        while(node != parent[node])
        {
            node = parent[node];
        }
        
        return node;
    }    
}