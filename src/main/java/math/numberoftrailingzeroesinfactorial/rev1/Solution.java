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
package math.numberoftrailingzeroesinfactorial.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        System.out.println(obj.countTrailingZeroes(2017));
        System.out.println(obj.countTrailingZeroes(1984));
        System.out.println(obj.countTrailingZeroes(2048));
        System.out.println(obj.countTrailingZeroes(10000));
    }
    
    // http://www.purplemath.com/modules/factzero.htm
    /* Take 2017 for example
     * 2017/5 == 403, there are 403 multiples of 5 in 2017
     * But each of these 403 numbers could also be multiples of 5 themselves, so there are 403/5 == 80
     * 80/5 == 16
     * 16/5 == 3
     * 3/5 == 0
     * Adding up all of these == 403 + 80 + 16 + 3
     */
    public int countTrailingZeroes(int n)
    {
        int count = 0;
        while(n > 0)
        {
            count += n/5;
            n /= 5;
        }
        return count;
    }
}
