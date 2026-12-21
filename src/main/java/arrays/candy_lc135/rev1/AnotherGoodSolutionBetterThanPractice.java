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

/**
 * @author aftabhassan
 *
 */
public class AnotherGoodSolutionBetterThanPractice {
    public static void main(String[] args) {
        AnotherGoodSolutionBetterThanPractice obj = new AnotherGoodSolutionBetterThanPractice();
        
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
        
        num[0] = 1;
        for (int i = 1; i < size; i++)
        {
            if(ratings[i]>ratings[i-1])
                num[i]=num[i-1]+1;
            else
                num[i] = 1;
        }
        
        int result = num[ratings.length-1];
        for (int i= size-2; i>=0 ; i--)
        {
            if(ratings[i] > ratings[i+1])
                num[i] = Math.max(num[i], num[i+1]+1);
            result += num[i];
        }
        return result;
    }
}
