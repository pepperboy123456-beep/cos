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
package binarysearch.validperfectsquare_lc367.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        
        Solution obj = new Solution();
        
        System.out.println( obj. isPerfectSquare( 16 ) );
    }
    
    public boolean isPerfectSquare(int num) {
        if (num < 1) return false;
        long left = 1, right = num;// long type to avoid 2147483647 case
      
        while (left <= right)
        {
          long mid = left + (right - left) / 2;
          
          System.out.println(mid);
          
          long t = mid * mid;
          
          if (t > num)
          {
            right = mid - 1;
          }
          else if (t < num)
          {
            left = mid + 1;
          }
          else
          {
            return true;
          }
        }
      
        return false;
      }
}
