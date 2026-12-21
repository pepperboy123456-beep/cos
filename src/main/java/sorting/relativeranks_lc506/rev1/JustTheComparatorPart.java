/*
 * JustTheComparatorPart.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package sorting.relativeranks_lc506.rev1;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 * http://stackoverflow.com/questions/42971566/getting-rank-of-element-upon-sorting-the-array
 */
public class JustTheComparatorPart {
    public static void main(String[] args) {
        int[] nums = {4, 1, 3, 2, 5};
        
        JustTheComparatorPart obj = new JustTheComparatorPart();
        
        obj.findIndexInSortedArray(nums);
    }
    
    public void findIndexInSortedArray(int[] nums)
    {
        Integer[] index = new Integer[nums.length];

        for (int i = 0; i < nums.length; i++)
        {
            index[i] = i;
        }

        Arrays.sort(index, new Comparator<Integer>()
            {
                @Override
                public int compare(Integer a, Integer b)
                {
                    print(index);
//                    print(nums);
                    System.out.println("");
                    System.out.println(a + "," + b);
                    return nums[b] - nums[a];
                }
            });

        print(index);
    }
    
    public void print(Integer[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
