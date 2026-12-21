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
public class TotalHammingDistance_LC477 {
    public static void main( String[] args ) {
        TotalHammingDistance_LC477 obj = new TotalHammingDistance_LC477();
        
        int[] nums = {4, 14, 2};
        System.out.println( obj.totalHammingDistance( nums ) );
    }

    public int totalHammingDistance(int[] a) {
        int total = 0;
        for(int i = 0;i<a.length;i++)
        {
            for(int j = i+1;j<a.length;j++)
                total += computeHammingDistanceBetweenTwoElements(a[i], a[j]);
        }
        return total;
    }
    
    public int computeHammingDistanceBetweenTwoElements(int a, int b)
    {
        return countSetBits (a ^ b);
    }
    
    public int countSetBits( int n )
    {
        int count = 0;
        while( n > 0)
        {
            if( (n & 1) == 1)
                count++;
            n = n>>1;
        }
        return count;
    }
}
