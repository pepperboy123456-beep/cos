/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package sorting.validtrianglenumber_lc611.rev1.attempt2;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
//        int[] a = {1, 100, 1000};
        int[] a = {1, 2, 3, 4, 5, 6};
        
        System.out.println(obj.triangleNumber(a));
    }
    
    public int triangleNumber(int[] a) {
        Arrays.sort(a);

        int count = 0;
        for(int i = a.length-1;i>=0;i--)
        {
            int l = 0;
            int r = i-1;
            
            while(l < r)
            {
                if(a[l] + a[r] > a[i])
                {
                    count += (r-l);
                    for(int k = l;k<r;k++)
                        System.out.println(k+","+r+","+i);
                    System.out.println("");
                    r--;
                }
                else
                {
                    l++;
                }    
            }
            
        }
        
        return count;
    }
}
