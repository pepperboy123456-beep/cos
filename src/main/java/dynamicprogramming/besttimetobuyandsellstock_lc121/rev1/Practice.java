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
package dynamicprogramming.besttimetobuyandsellstock_lc121.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        int[] a = {7, 1, 5, 3, 6, 4};
        
        Practice obj = new Practice();
        
        System.out.println(obj.maxProfit(a));
    }
    
    public int maxProfit(int[] a) {
        
        if(a == null || a.length==0)
            return 0;
        int maxProfit = 0;
        
        int maxPrice = a[a.length-1];
        /*
         * We are buying on the ith day, and selling on any day
         * which comes after this day, and has the maxPrice
         */
        for(int i = a.length-1;i>=0;i--)
        {
            maxPrice = Math.max(maxPrice, a[i]);
            maxProfit = Math.max(maxProfit, maxPrice-a[i]);
        }
       
        return maxProfit;
    }
}
