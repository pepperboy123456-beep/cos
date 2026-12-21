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

import java.util.HashSet;
import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class IterativeDFS {
    public static void main(String[] args) {
        
    }
    
    public int findCircleNum(int[][] a) {
        
        if(a == null || a.length == 0 || a[0].length == 0)
            return 0;
        
        int count = 0;
        HashSet<Integer> visited = new HashSet<>();
        Stack<Integer> toDo = new Stack<>();
        
        for(int i = 0;i<a.length;i++)
        {
            if(visited.contains(i))
                continue;
            
            count++;
            toDo.add(i);
            visited.add(i);
            while(toDo.size() > 0)
            {
                int currentRow = toDo.pop();
                for(int j = 0;j<a[0].length;j++)
                {
                    if(a[currentRow][j] == 1 && !visited.contains(j))
                    {
                        toDo.add(j);
                        visited.add(j);
                    }
                }
            }
        }
                
        return count;
    }
}
