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

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 * I think it's true to say that, if two nodes have a common ancestor that is not one of them,
 * then it forms a cycle.
 */
public class Solution {
    
    public static void main(String[] args) {
        Solution obj = new Solution();
        int[][] edges =  { {0,1}, {2,1}, {2,0}, {2,4}};
        
        System.out.println(obj.validTree(5, edges));
    }
    
    public boolean validTree(int n, int[][] edges) {
        
        int[] track = new int[n];
        Arrays.fill(track, -1);
        
        for(int i = 0;i<edges.length;i++)
        {
            int ancestorA = find(track, edges[i][0]);
            int ancestorB = find(track, edges[i][1]);
            
            if(ancestorA == ancestorB)
                return false;
            
            track[ancestorB] = ancestorA;
        }
        
        // In a tree, n nodes can only have and must have n-1 edges
        // a. If there are more than n-1 edges, 
        //    for example, int[][] edges = {{0, 1}, {1, 2}, {0, 2}}; has 3 nodes, and 3 edges
        //    that means, there is more than path to a node, which is not allowed in a tree
        // b. If there is less than n-1 edges, for example int[][] edges = {{0, 1}, {1, 2}, {3, 4}};
        //    it means there are unconnected components, so again, it's not a tree
        return (edges.length == (n-1));
    }
    
    public int find( int[] track, int i )
    {
        if(track[i] == -1)
            return i;
        return find(track, track[i]);
    }
    
    
}