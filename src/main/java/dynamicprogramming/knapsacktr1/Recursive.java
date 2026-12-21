/*
 * Recursive.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.knapsacktr1;

/**
 * @author aftabhassan
 *
 */
public class Recursive {
    public static void main(String[] args) {
        Recursive obj = new Recursive();
        
        int n = 7;
        int[] w = {1, 3, 4, 5};
        int[] b = {1, 4, 5, 7};
        System.out.println(obj.maxValKnapSack(n, w, b));
    }
    
    public int maxValKnapSack(int n, int[] w, int[] b)
    {
        return maxValKnapSackHelper(n, w, b);
    }
    
    public Integer maxValKnapSackHelper(int n, int[] w, int[] b)
    {
        if(n < 0)
            return null;
        if(n == 0)
            return 0;
        
        Integer maxVal = null;
        for(int i =0;i<w.length;i++)
        {
            Integer val = maxValKnapSackHelper(n-w[i], w, b);
            if(val != null)
            {
                val += b[i];
            }
            
            if(maxVal == null || (val!=null && val>maxVal))
                maxVal = val;
        }
        
        return maxVal;
    }
}
