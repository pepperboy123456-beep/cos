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
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        System.out.println(obj.countNumbersWithUniqueDigits(3));
    }
    
    public int countNumbersWithUniqueDigits(int n) {
        
        if(n == 0)
            return 1;
        
        int output = 10;
        int variable = 9;
        int next = 9;
        
        int i = 2;
        while(i <= n)
        {
            variable = variable*next;
            next--;
            
            output += variable;
            i++;
        }
        
        return output;
    }
}
