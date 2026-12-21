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
package arrays.mergetwosortedarrays;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        int[] a = {1, 4, 7, 8};
        int[] b = {2, 3, 5, 6, 9};
        int[] output = obj.merge(a, b);
        
        for(int i= 0;i<output.length;i++)
            System.out.print(output[i] + " ");
    }
    
    public int[] merge(int[] a, int[] b)
    {
        int[] output = new int[a.length + b.length];
        
        int aPointer = 0;
        int bPointer = 0;
        int i = 0;
        for(;i<Math.min(a.length, b.length);i++)
        {
            if(a[aPointer] <= b[bPointer])
                output[i] = a[aPointer++];
            
            else
                output[i] = b[bPointer++];
        }
        
        while(aPointer < a.length)
            output[i++] = a[aPointer++];
        
        while(bPointer < b.length)
            output[i++] = b[bPointer++];
        
        return output;
    }
}
