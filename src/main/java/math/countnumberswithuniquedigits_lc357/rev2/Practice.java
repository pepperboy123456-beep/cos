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
package math.countnumberswithuniquedigits_lc357.rev2;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        System.out.println(obj.countNumbersWithUniqueDigits(2));
    }
    
    public int countNumbersWithUniqueDigits(int n) {
        
        if(n == 0)
            return 1;
        
        int output = 1;
        for(int i = 1;i<=n;i++)
        {
            int possibilities = 9;
            int outputHere = possibilities;
            for(int j = 1;j<i;j++)
            {
                outputHere *= possibilities;
                if(j != 0)
                    possibilities--;
            }
            
            output += outputHere;
        }
        
        return output;
    }
}
