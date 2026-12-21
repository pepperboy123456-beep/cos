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
package arrays.removeelement_lc27;

/**
 * @author aftabhassan
 *
 */
public class RemoveElement_LC27 {
    public static void main(String[] args) {
        
    }
    
    public int removeElement(int[] a, int val) {
        int start = 0;
        
        for(int i = 0;i<a.length;i++)
        {
            if(a[i]!=val)
                a[start++] = a[i];
        }
        
        return start;
    }
}
