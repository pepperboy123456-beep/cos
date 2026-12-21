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
package arrays.mergesortedarray_lc88;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        int[] nums1 = {1, 2, 4, 5, 6, 0};
        int[] nums2 = {3};
        int m = 5;
        int n = 1;
        
        Aftab obj = new Aftab();
        
        obj.merge(nums1, m, nums2, n);
        
        for(int i = 0;i<nums1.length;i++)
            System.out.print(nums1[i] + " ");
    }
    
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        
        if(nums2 == null || nums2.length == 0)
            return;
        
        int i = nums1.length-1;
        m--;
        n--;
        while(m >=0 && n >= 0)
        {
            if(nums1[m] >= nums2[n])
                nums1[i--] = nums1[m--];
            else
                nums1[i--] = nums2[n--];
        }
        while(m >=0)
            nums1[i--] = nums1[m--];
        while(n >= 0)
            nums1[i--] = nums2[n--];
    }
}
