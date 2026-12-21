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
package bitmanipulation.numberof1bits_lc191.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        
    }
    
    /*
     * 2. Brian Kernighan’s Algorithm:
            Subtraction of 1 from a number toggles all the bits (from right to left)
            till the rightmost set bit(including the righmost set bit).
            
            So if we subtract a number by 1 and do bitwise & with itself (n & (n-1)),
            we unset the righmost set bit.
            
            If we do n & (n-1) in a loop and count the no of times loop executes we get the set bit count.
     */
    public int hammingWeight(int n) {
        
        int count = 0;
        while(n > 0)
        {
            n = n&(n-1);
            count++;
        }
        
        return count;
    }
}
