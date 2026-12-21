/*
 * Recursive.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.partitionequalsubsetsum_lc416.rev1;

/**
 * @author aftabhassan
 *
 */
public class Iterative {
    public static void main(String[] args) {
        
        Iterative obj = new Iterative();
//        int[] a = {1, 5, 11, 5};
//        int[] a = {1, 2, 3, 5};
//        int[] a = {2, 3, 7, 8, 10};
        int[] a = {1, 2, 4};
        
        System.out.println(obj.canPartition(a));
    }
    
    public boolean canPartition(int[] a) {
        
        if(a == null || a.length == 0)
            return false;
        
        int sum = 0;
        for(int i = 0;i<a.length;i++)
            sum += a[i];
        if(sum%2 == 1)
            return false;
        return canPartition(a, sum/2);
    }
    
    public boolean canPartition(int[] a, int sum) {
        
        boolean[][] DP = new boolean[a.length][sum+1];
        
        for(int i = 0;i<a.length;i++)
            DP[i][0] = true;
        
        for(int i = 0;i<a.length;i++)
        {
            for(int j = 0;j<=sum;j++)
            {
                if(j-a[i] >= 0 && (i-1)>=0 && DP[i-1][j-a[i]] == true)
                    DP[i][j] = true;
                
                if( (i-1)>=0 && (DP[i-1][j] == true))
                    DP[i][j] = true;
            }
        }
        
        return DP[a.length-1][sum];
    }
    
//    public boolean canPartition(int[] a, int sum) {
//        
//        boolean[][] DP = new boolean[a.length][sum+1];
//        
//        DP[0][a[0]] = true;
//        for(int i = 0;i<a.length;i++)
//            DP[i][0] = true;
//        
//        for(int i = 1;i<a.length;i++)
//        {
//            for(int j = 0;j<=sum;j++)
//            {
//                if(j-a[i] >= 0 && DP[i-1][j-a[i]] == true)
//                    DP[i][j] = true;
//                
//                if(DP[i-1][j] == true)
//                    DP[i][j] = true;
//            }
//        }
//        
//        return DP[a.length-1][sum];
//    }
       
}
