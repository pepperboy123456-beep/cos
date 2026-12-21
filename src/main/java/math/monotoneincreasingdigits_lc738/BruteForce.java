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
package math.monotoneincreasingdigits_lc738;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class BruteForce {
    public static void main(String[] args) {
        BruteForce obj = new BruteForce();
        
        System.out.println(obj.monotoneIncreasingDigits(332));
    }
    
    public int monotoneIncreasingDigits(int n)
    {
        for(int i = n;i>=0;i--)
        {
            if(isMonotoneIncreasing(i))
                return i;
        }
        
        return -1;
    }
    
    public boolean isMonotoneIncreasing(int n)
    {
        char[] arr = String.valueOf(n).toCharArray();
        Arrays.sort(arr);
        String str = String.valueOf(arr);
        return str.equals(String.valueOf(n));
    }
}
