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
package dynamicprogramming.besttimetobuyandsellstockiii_lc123.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice2 {
    
    public static void main(String[] args) {
//        int[] a = {1, 4, 3, 5, 8, 6, 9};
//        int[] a = {1, 5, 100, 200};
        int[] a = {1, 100, 3, 0, 100};
        
        Practice2 obj = new Practice2();
        
        System.out.println(obj.maxProfit(a));
    }
    
    public int maxProfit(int[] a) 
    {
        if(a == null || a.length == 0)
            return 0;
        
        int[] firstTransactionProfit = new int[a.length];
        int[] secondTransactionProfit = new int[a.length];
        
        int minBuy = a[0];
        for(int i = 1;i<a.length;i++)
        {
            minBuy = Math.min(minBuy, a[i]);
            firstTransactionProfit[i] = Math.max(firstTransactionProfit[i-1], a[i]-minBuy);
        }
        
        int maxSell = a[a.length-1];
        for(int i = a.length-2;i>=0;i--)
        {
            maxSell = Math.max(maxSell, a[i]);
            secondTransactionProfit[i] = Math.max(secondTransactionProfit[i+1], maxSell-a[i]);
        }
        
        int maxProfit = 0;
        for(int i = 0;i<a.length;i++)
        {
            maxProfit = Math.max(maxProfit, firstTransactionProfit[i]+secondTransactionProfit[i]);
        }
        return maxProfit;
    }
}
