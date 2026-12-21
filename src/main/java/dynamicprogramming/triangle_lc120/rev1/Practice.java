/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.triangle_lc120.rev1;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
//        [
//         [2],
//        [3,4],
//       [6,5,7],
//      [4,1,8,3]
//    ]
        List<List<Integer>> triangle = new ArrayList<>();
        List<Integer> al1 = new ArrayList<>();
        al1.add(2);
        
        List<Integer> al2 = new ArrayList<>();
        al2.add(3);al2.add(4);
        
        List<Integer> al3 = new ArrayList<>();
        al3.add(6);al3.add(5);al3.add(7);
        
        List<Integer> al4 = new ArrayList<>();
        al4.add(4);al4.add(1);al4.add(8);al4.add(3);
        
        triangle.add(al1);triangle.add(al2);triangle.add(al3);triangle.add(al4);
        System.out.println(obj.minimumTotal(triangle));
    }
    
    public int minimumTotal(List<List<Integer>> triangle) {
        
        int size = triangle.size();
        int[] dp = new int[triangle.get(size-1).size()];
        
        for(int i = 0;i<triangle.get(size-1).size();i++)
            dp[i] = triangle.get(size-1).get(i);
        
        for(int i = size-2;i>=0;i--)
        {
            for(int j = 0;j<triangle.get(i).size();j++)
            {
                dp[j] = Math.min(triangle.get(i).get(j)+dp[j], triangle.get(i).get(j)+dp[j+1]);
            }
        }
        
        return dp[0];
    }
}
