/*
 * SmallestGoodBaseCopied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarysearch.smallestgoodbase_lc483.rev1;

/**
 * @author aftabhassan
 *
 */
/*
 * https://leetcode.com/contest/leetcode-weekly-contest-16b/problems/smallest-good-base/
 * 
 * https://discuss.leetcode.com/topic/76357/java-binary-search-solution-9-ms/3
 * https://discuss.leetcode.com/topic/76337/java-accepted-answer-11ms/8
 */
public class SmallestGoodBase_LC483 {
    public static void main( String[] args ) {
        SmallestGoodBase_LC483 obj = new SmallestGoodBase_LC483();
        System.out.println( obj.smallestGoodBase( "13" ) );
    }
    
    public String smallestGoodBase(String n) {
   
        /* convert String to double */
        double num = 0;
        for (char c : n.toCharArray()) num = num * 10 + c - '0';
        
        /* Trying out with different powers */
        double x = 1;
        for (int base = 2; base < 200; base++) {
                double k = findPower(num, base);
                System.out.println("base=="+base+",k=="+k);
                if (k != -1) return String.valueOf(base);            
        }
        
        /* worst case, 11 will be the answer, so base is 1 less than the number */
        return String.valueOf((int)num - 1);
    }
    
    // Summing up the power, once we've fixed which power we're checking for, is done using binary search,
    // But choosing the power is done iteratively    
    private int findPower(double num, int base) {
        /* for this power, the base has to be somewhere here 
         * Basically, num to the power (1/p) */
        double l = 1, r = Math.ceil( (double)(Math.log( num )/Math.log( base )) );
        
        /* we're doing binary search because we want to find something close to this 
         * The base lies between l and r 
         *  l is always 1
         *  r is num to the power (1/p)  because, 
         *                               if log 32 to the base 2 = 5, 
         *                               then 2^5 = 32, 
         *                               or 32^(1/5) = 2 
         *                               or num ^ (1/power) = base
         *                               - since we want to find the base, given num and power, this is the best form */
        while (l <= r) {
            double power = Math.ceil( (r + l)/ 2 );
            double sum = 0;
            
            /* look : this is linear, basically doing 1*3^0 + 1*3^1 + 1*3^2 until it equals sum */
            for (int i = 0; i <= power; i++) {
                sum += Math.pow( base, i );
            }
            if (sum == num) return (int)power;
            else if (sum > num) r = power-1;
            else l = power+1;
        }
        return -1;
    }
}
