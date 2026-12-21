/*
 * DutchNationalFlag.java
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
public class TwoPass {
    public static void main(String[] args) {
        TwoPass obj = new TwoPass();
        
//        System.out.println(obj.DutchFlagSort("GGRGRGGGR"));
        System.out.println(obj.DutchFlagSort("GRGRRGBG"));
    }
    
    public String DutchFlagSort(String strColoredBalls) {
        
        char[] str = strColoredBalls.toCharArray();
        
        // segrergating [Rs | GsBs]
        int index = segregate0s_1s2s(str, 0, str.length-1);
        
        // segrergating [Gs | Bs]
        index = segregate1s_2s(str, index, str.length-1);
                
        return String.valueOf(str);
    }
    
    public int segregate0s_1s2s(char[] a, int low, int high)
    {
        while(low<a.length && high >=0 && low < high)
        {
            while( low<a.length && a[low] == 'R')
                low++;
            
            while(high >=0 && (a[high] == 'G' || a[high] == 'B') )
                high--;
            
            if(low<a.length && high >=0 && low < high)
            {
                swap(a, low, high);
                low++;
                high--;
            }
        }
        
        return low;
    }
    
    public int segregate1s_2s(char[] a, int low, int high)
    {
        while( low<a.length && high >=0 && low < high)
        {
            while(low<a.length && a[low] == 'G')
                low++;
            
            while(high >=0 && a[high] == 'B')
                high--;
            
            if(low<a.length && high >=0 && low < high)
            {
                swap(a, low, high);
                low++;
                high--;
            }
        }
        
        return low;
    }
    
    public void swap(char[] a, int i, int j)
    {
        char t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
    
    public void print(char[] a)
    {
        System.out.println(String.valueOf(a));
    }
}
