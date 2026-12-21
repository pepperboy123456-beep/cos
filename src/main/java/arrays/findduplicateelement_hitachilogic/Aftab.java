/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.findduplicateelement_hitachilogic;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        int[] a = {3, 1, 2, 2};
        System.out.println(obj.findDuplicateElement(a));
    }
    
    public Integer findDuplicateElement(int[] a)
    {
        if(a == null || a.length == 0)
            return null;
        
        for(int i = 0;i<a.length;i++)
        {
            while(i != a[i]-1)
            {
                if(a[a[i]-1] == a[i])
                    return a[i];
                swap(a, i, a[i]-1);                
            }                 
        }
        
        return null;
    }
    
    public void swap(int[] a, int i, int j)
    {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
