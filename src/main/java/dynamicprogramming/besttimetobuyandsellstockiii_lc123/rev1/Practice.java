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
public class Practice {
    
    public static void main(String[] args) {
//        int[] a = {1, 4, 3, 5, 8, 6, 9};
//        int[] a = {1, 5, 100, 200};
        int[] a = {1, 100, 3, 0, 100};
        
        Practice obj = new Practice();
        
        System.out.println(obj.maxProfit(a));
    }
    
    public int maxProfit(int[] a) 
    {
        if(a == null || a.length == 0)
            return 0;
        
        int sumOfProfits = 0;
        
        // first transaction, trying to sell with price a[i], bought at minPriceSoFar 
        int[] firstTransactionProfit = new int[a.length];
        int minPriceSoFar = a[0];
        for(int i = 1;i<a.length;i++)//okay to start from 1, because a[0]-a[0] is anyways 0
        {
            minPriceSoFar = Math.min(minPriceSoFar, a[i]); 
            firstTransactionProfit[i] = Math.max(firstTransactionProfit[i-1], a[i]-minPriceSoFar);
        }
        
        // second transaction, trying to buy at price a[i], sold at maxPriceFromHereTillEnd
        int[] secondTransactionProfit = new int[a.length];
        int maxPriceFromHereTillEnd = a[a.length-1];
        for(int i = a.length-2;i>=0;i--)//okay to start from a.length-2, because a[a.length-1]-a[a.length-1] is anyways 0
        {
            maxPriceFromHereTillEnd = Math.max(maxPriceFromHereTillEnd, a[i]); 
            secondTransactionProfit[i] = Math.max(secondTransactionProfit[i+1], maxPriceFromHereTillEnd-a[i]);
        }
        
        // adding up the two transactions
        for(int i = 0;i<a.length;i++)
        {
            sumOfProfits = Math.max(sumOfProfits, firstTransactionProfit[i]+secondTransactionProfit[i]);
        }
        return sumOfProfits;
    }
}
