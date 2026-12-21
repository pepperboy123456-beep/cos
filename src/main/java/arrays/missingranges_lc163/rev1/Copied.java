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
package arrays.missingranges_lc163.rev1;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    
    public static void main( String[] args ) {
        Copied obj = new Copied();
        
        int[] a = {};
        System.out.println( obj.findMissingRanges( a, -3, -1 ) );
    }
    
    public List<String> findMissingRanges(int[] a, int lo, int hi) {
        List<String> res = new ArrayList<String>();
        
        // the next number we need to find
        int next = lo;
        
        for (int i = 0; i < a.length; i++) {
          // not within the range yet
          if (a[i] < next) continue;
          
          // continue to find the next one
          if (a[i] == next) {
            next++;
            continue;
          }
          
          // get the missing range string format
          res.add(getRange(next, a[i] - 1));
          
          // now we need to find the next number
          next = a[i] + 1;
        }
        
        // do a final check
        if (next <= hi) res.add(getRange(next, hi));

        return res;
      }

      String getRange(int n1, int n2) {
        return (n1 == n2) ? String.valueOf(n1) : String.format("%d->%d", n1, n2);
      }
}