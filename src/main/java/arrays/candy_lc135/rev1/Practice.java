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
package arrays.candy_lc135.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
//        int[] a = {1, 3, 4, -1, 5};
//        int[] a = {1, 2, 3, 4, 5};
//        int[] a = {1, 2, 3, 2, 1};
        int[] a = {1, 5, 3, 2, 4};
//        int[] a = {4, 2, 3, 4, 1};
        System.out.println(obj.candy(a));
    }
    
    public int candy(int[] ratings)
    {
        int size=ratings.length;
        
        if(size<=1)
            return size;
        
        int[] num = new int[ratings.length];
        Arrays.fill(num, 1);
        
        for (int i = 1; i < size; i++)
        {
            if(ratings[i]>ratings[i-1])
                num[i]=num[i-1]+1;
        }

        for (int i= size-2; i>=0 ; i--)
        {
            if(ratings[i] > ratings[i+1])
                num[i] = Math.max(num[i], num[i+1]+1);
        }
        
        int result=0;
        for (int i = 0; i < size; i++)
        {
            result+=num[i];
        }
        return result;
    }
}
