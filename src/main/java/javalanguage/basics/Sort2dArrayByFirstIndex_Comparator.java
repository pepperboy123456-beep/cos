/*
 * Sort2dArrayByFirstIndex_Comparator.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.basics;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 *
 */
public class Sort2dArrayByFirstIndex_Comparator {
    int[][] a = { {5,6}, {1,2}, {3,4}, {7,8} }; 
    
    public static void main(String[] args) {
        Sort2dArrayByFirstIndex_Comparator obj = new Sort2dArrayByFirstIndex_Comparator();
        
        obj.test();
        obj.print();
    }
    
    public void test()
    {
        Arrays.sort(a, new FirstDimensionComparator());
    }

    public void print()
    {
        for(int i = 0;i<a.length;i++)
        {
            for(int j = 0;j<a[0].length;j++)
            {
                System.out.print( a[i][j] + " ");
            }
            System.out.println("");
        }
    }
}

class FirstDimensionComparator implements Comparator<int[]>
{
    public int compare(int[] a1, int[] a2)
    {
        return a1[0]-a2[0];
    }
}
