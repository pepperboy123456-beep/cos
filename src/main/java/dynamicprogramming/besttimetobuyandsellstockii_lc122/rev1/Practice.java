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
package dynamicprogramming.besttimetobuyandsellstockii_lc122.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        
    }
    
    public int maxProfit(int[] prices) {
       if(prices == null || prices.length == 0)
           return 0;
       
       int current = prices[0];
       int total = 0;
       for(int i = 0;i<prices.length;i++)
       {
           if(prices[i] > current)
           {
               total += (prices[i]-current);
               current = prices[i];
           }
       }
       
       return total;
    }
}
