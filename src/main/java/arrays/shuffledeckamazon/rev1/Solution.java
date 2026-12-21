/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.shuffledeckamazon.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        
    }
    
    public void shuffle(int[] a, int i)
    {
        if(i > 0)
        {
            int index = getRandom(0, i);
            
            shuffle(a, i-1);
            swap(a, index, i);
        }
    }
    
    public int getRandom(int low, int high)
    {
        return low+ (int)Math.random()*(high-low+1);
    }
    
    public void swap(int[] a, int i, int j)
    {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
