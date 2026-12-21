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
package sorting.dutchnationalflag.rev1;

/**
 * @author aftabhassan
 *
 */
public class PracticeOnePass {
    
    /*Driver function to check for above functions*/
    public static void main (String[] args)
    {
//        int a[] = {0, 1, 1, 0, 1, 2, 1, 2, 0, 0, 0, 1};
        int a[] = {0, 2, 0, 1};

        PracticeOnePass obj = new PracticeOnePass();
        
        obj.print(a);
        obj.dutchNationalFlag(a);
        obj.print(a);        
    }
    
    public void dutchNationalFlag(int a[])
    {
        if(a == null || a.length == 0)
            return;
        
        int low = 0;
        int high = a.length-1;
        int mid = 0;
        while(mid <= high)
        {
            switch(a[mid])
            {
                case 0:
                {
                    swap(a, low, mid);
                    low++;
                    mid++;
                    break;
                }
                
                case 1:
                {
                    mid++;
                    break;
                }
                
                case 2:
                {
                    swap(a, mid, high);
                    high--;
                    break;
                }
            }
        }
    }
 
    public void print(int[] a)
    {
        for(int i = 0; i < a.length; i++)
            System.out.print(a[i]+" ");
        System.out.println("");
    }
 
    public void swap(int[] a, int i, int j )
    {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
