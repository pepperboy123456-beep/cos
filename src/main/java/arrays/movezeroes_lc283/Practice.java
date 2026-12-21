/*
 * RemoveElement_LC27.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.movezeroes_lc283;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        int[] a = {0, 1, 0, 3, 12};
        
        Practice obj = new Practice();
        
        obj.moveZeroes(a);
    }
    
    // [0, 1, 0, 3, 12]
    public void moveZeroes(int[] a) {
        int low = 0;
        for(int i = 0;i<a.length;i++)
        {
            if(a[i] != 0)
            {
                a[low++] = a[i];
            }
            
            if(i!=low-1)
                a[i] = 0;
        }
    }       
}
