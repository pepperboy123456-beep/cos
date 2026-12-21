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
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
//        System.out.println(obj.monotoneIncreasingDigits(332));
//        System.out.println(obj.monotoneIncreasingDigits(1234));
        System.out.println(obj.monotoneIncreasingDigits(100));            
//        System.out.println(obj.monotoneIncreasingDigits(1444267));
    }
    
    public int monotoneIncreasingDigits(int n)
    {
        String str = String.valueOf(n); 
        char[] arr = str.toCharArray();
        int start = 0;
        
        for(int i = 0;i<arr.length-1;i++)
        {
            if(arr[i] > arr[i+1])
            {
                arr[start]--;
//                for(int j = start+1;j<=i+1;j++)
                for(int j = start+1;j<arr.length;j++)
                    arr[j] = '9';
            }
            else if(arr[i] < arr[i+1]) // if it's ==, you cannot advance
                start = i+1;//definitely not this i, maybe the next
        }
        
        return Integer.valueOf(String.valueOf(arr));
    }
}
