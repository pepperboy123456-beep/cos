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

/**
 * @author aftabhassan
 *
 */
public class AftabSolutionNotMostOptimalAlgorithm {
    public static void main(String[] args) {
        AftabSolutionNotMostOptimalAlgorithm obj = new AftabSolutionNotMostOptimalAlgorithm();
        
        System.out.println(obj.monotoneIncreasingDigits(332));
        System.out.println(obj.monotoneIncreasingDigits(1234));
        System.out.println(obj.monotoneIncreasingDigits(100));               
        System.out.println(obj.monotoneIncreasingDigits(1444267));
    }
    
    public int monotoneIncreasingDigits(int n)
    {
        String str = String.valueOf(n); 
        char[] arr = str.toCharArray();
        int lastIndexChanged = -1;
        
        for(int i = 0;i<arr.length-1;i++)
        {
            if(arr[i] > arr[i+1])
            {
                int current = arr[i];
                arr[i+1] = '9';
                int j = i;
                for(;j>0 && arr[j-1]==current && j > lastIndexChanged;j--)
                    arr[j] = '9';
                if(j > lastIndexChanged)
                    arr[j] = --arr[j];//not arr[j] = arr[j]-- 
                lastIndexChanged = i+1;
            }
        }
        
        return Integer.valueOf(String.valueOf(arr));
    }
}
