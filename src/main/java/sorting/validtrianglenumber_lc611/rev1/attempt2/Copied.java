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
public class Copied {
    public static void main(String[] args) {
        Copied obj = new Copied();
        
        int[] a = {1, 100, 1000};
        
        System.out.println(obj.triangleNumber(a));
    }
    
    public int triangleNumber(int[] A) {
        Arrays.sort(A);
        int count = 0, n = A.length;
        for (int i=n-1;i>=2;i--)
        {
            int l = 0, r = i-1;
            while (l < r) {
                if (A[l] + A[r] > A[i]) {
                    count += r-l;
                    r--;
                }
                else l++;
            }
        }
        return count;
    }
}
