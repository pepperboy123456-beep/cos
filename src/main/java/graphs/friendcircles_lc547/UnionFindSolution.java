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

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class UnionFindSolution {
    public static void main(String[] args) {
        
    }
    
    public int findCircleNum(int[][] a) {
        
        if(a == null || a.length == 0 || a[0].length == 0)
            return 0;
        
        int count = 0;
        int[] parent = new int[a.length];
        Arrays.fill(parent, -1);
        for(int i = 0;i<a.length;i++)
        {
            for(int j = 0;j<a[0].length;j++)
            {
                if(a[i][j] == 1 && i!=j)
                {
                    union(parent, i, j);
                }
            }
        }
        
        for(int i = 0;i<parent.length;i++)
        {
            if(parent[i] == -1)
                count++;
        }
        
        return count;
    }
    
    public void union(int[] parent, int i, int j)
    {
        int iParent = findParent(parent, i);
        int jParent = findParent(parent, j);
        if(iParent != jParent)//Aftab : Don't miss this line
            parent[iParent] = jParent;
    }
    
    public int findParent(int[] parent, int i)
    {
        if(parent[i] == -1)
            return i;
        return findParent(parent, parent[i]);
    }
}
