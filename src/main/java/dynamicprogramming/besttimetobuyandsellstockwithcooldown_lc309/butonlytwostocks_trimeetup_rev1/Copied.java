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
package dynamicprogramming.besttimetobuyandsellstockwithcooldown_lc309.butonlytwostocks_trimeetup_rev1;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    public static void main(String[] args) {
        
    }
    
    public int maxProfit(int[] prices)
    {
        int sell = 0, prev_sell = 0, buy = Integer.MIN_VALUE, prev_buy;
        for (int price : prices)
        {
            prev_buy = buy;
            buy = Math.max(prev_sell - price, prev_buy);
            
            prev_sell = sell;
            sell = Math.max(prev_buy + price, prev_sell);
        }
        return sell;
    }
}
