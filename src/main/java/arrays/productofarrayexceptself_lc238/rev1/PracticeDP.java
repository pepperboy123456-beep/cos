/*
 * DivisionMethod.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.productofarrayexceptself_lc238.rev1;

/**
 * @author aftabhassan
 *
 */
public class PracticeDP {
    public static void main(String[] args) {
        PracticeDP obj = new PracticeDP();
        
//        int[] a = {1, 0};
        int[] a = {2, 3, 4};
        int[] output = obj.productExceptSelf(a);
        
        obj.print(output);
    }
    
    public int[] productExceptSelf(int[] a) {
        if(a == null || a.length == 0)
            return new int[0];
        
        int[] output = new int[a.length];
        int[] left = new int[a.length];
        int[] right = new int[a.length];
        
        left[0] = 1;
        for(int i = 1;i<a.length;i++)
        {
            left[i] = left[i-1] * a[i-1];
        }
        
        right[a.length-1] = 1;
        for(int i = a.length-2;i>=0;i--)
        {
            right[i] = right[i+1] * a[i+1];
        }
        
        for(int i = 0;i<a.length;i++)
            output[i] = left[i] * right[i];
        
        return output;
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
    }
}
