/*
 * BestTimeToBuyAndSellStockIII_LC123.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.besttimetobuyandsellstockiii_lc123.variant;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    
    public static void main(String[] args) {
//        int[] a = {1, 4, 3, 5, 8, 6, 9};
        int[] a = {1, 5, 100, 200};
        
        Solution obj = new Solution();
        
        System.out.println(obj.maxProfit(a));
    }
   
    /* 
     * This is a variant where you can complete at most 2 transactions, but you don't have to sell the existing
     * stock before buying a new one.
     * You can do B1B2S1S2
     */
    public int maxProfit(int[] a) 
    {
        if(a == null || a.length == 0)
            return 0;
        
        Arrays.sort(a);
        int profit = 0;
        int low = 0;
        int high = a.length-1;
        int count = 2;//Whenever counter is something related to index, chances are, you do >= 0, when it's
        // a human count, you generally do count>0, like we do here
        
        while( (low < high) && (count > 0) )
        {
            profit += (a[high]-a[low]);
            high--;
            low++;
            count--;
        }
        
        return profit;
    }
}
