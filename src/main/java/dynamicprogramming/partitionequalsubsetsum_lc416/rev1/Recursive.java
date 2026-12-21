/*
 * Recursive.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.partitionequalsubsetsum_lc416.rev1;

/**
 * @author aftabhassan
 *
 */
public class Recursive {
    public static void main(String[] args) {
        
        Recursive obj = new Recursive();
//        int[] a = {1, 5, 11, 5};
        int[] a = {1, 2, 3, 5};
        
        System.out.println(obj.canPartition(a));
    }
    
    public boolean canPartition(int[] a) {
        
        if(a == null || a.length == 0)
            return false;
        
        int sum = 0;
        for(int i = 0;i<a.length;i++)
            sum += a[i];
        if(sum%2 == 1)
            return false;
        return canPartition(a, sum/2, 0);
    }
    
    public boolean canPartition(int[] a, int sum, int i) {
        
        if(sum == 0)
            return true;
        
        if(i == a.length)
            return false;
        
        boolean including = canPartition(a, sum-a[i], i+1);
        boolean notIncluding = canPartition(a, sum, i+1);
        
        return including || notIncluding;
    }
}
