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
package dynamicprogramming.uniquebinarysearchtrees_lc96.rev1;

/**
 * @author aftabhassan
 *
 */
public class Recursive_TLE_RecRetTotalRet {
    public static void main(String[] args) {
        Recursive_TLE_RecRetTotalRet obj = new Recursive_TLE_RecRetTotalRet();
        
        System.out.println(obj.numTrees(5));
    }
    
    public int numTrees(int n) {

        if(n == 0)
            return 1;
        
        int children = n-1;
        int totalret = 0;
        int ret = 0;
        for(int i = 0;i<=children;i++)
        {
            int recLeft = numTrees(i);
            int recRight = numTrees(children-i);
            ret = recLeft * recRight;
            totalret += ret;
        }
        
        return totalret;
    }
    
}
