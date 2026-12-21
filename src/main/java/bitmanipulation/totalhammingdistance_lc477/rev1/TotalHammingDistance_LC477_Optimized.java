/*
 * TotalHammingDistance_LC477.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package bitmanipulation.totalhammingdistance_lc477.rev1;

/**
 * @author aftabhassan
 *
 */
/*
 * https://leetcode.com/problems/total-hamming-distance/
 * explanation : https://discuss.leetcode.com/topic/72104/java-solution-with-explanation
 */
public class TotalHammingDistance_LC477_Optimized {
    public static void main( String[] args ) {
        TotalHammingDistance_LC477_Optimized obj = new TotalHammingDistance_LC477_Optimized();
        
        int[] nums = {4, 14, 2};
        System.out.println( obj.totalHammingDistance( nums ) );
    }

    public int totalHammingDistance(int[] a) {
        int total = 0;

        for(int i = 0;i<31;i++)
        {
            int countOnesInThisColumn = 0;
            for(int j = 0;j<a.length;j++)
            {
                if ( ((a[j] >>i)& 1) == 1)
                    countOnesInThisColumn++;
            }
            total += (a.length-countOnesInThisColumn)*countOnesInThisColumn;
        }
        
        return total;
    }
}
