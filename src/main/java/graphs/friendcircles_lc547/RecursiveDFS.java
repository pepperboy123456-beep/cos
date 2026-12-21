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
package graphs.friendcircles_lc547;

/**
 * @author aftabhassan
 *
 */
public class RecursiveDFS {
    public static void main(String[] args) {
        
    }
    
    public int findCircleNum(int[][] a) {
        
        if(a == null || a.length == 0 || a[0].length == 0)
            return 0;
        
        int count = 0;
        int[] visited = new int[a.length];
        for(int i = 0;i<a.length;i++)
        {
            if(visited[i] == 0)
            {
                count++;
                visited[i] = 1;
                dfs(a, i, visited);
            }
        }
                
        return count;
    }
    
    public void dfs(int[][] a, int i, int[] visited)
    {
        for(int j = 0;j<a[0].length;j++)
        {
            if(a[i][j] == 1 && visited[j] == 0)
            {
                visited[j] = 1;
                dfs(a, j, visited);
            }
        }
    }
}
