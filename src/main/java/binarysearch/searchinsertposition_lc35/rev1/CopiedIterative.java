/*
 * Practice.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarysearch.searchinsertposition_lc35.rev1;

/**
 * @author aftabhassan
 *
 */
public class CopiedIterative {
    public static void main(String[] args) {
        int[] a = {10, 30, 50, 70, 90, 100};
        
        CopiedIterative obj = new CopiedIterative();
        
        System.out.println(obj.searchInsert(a, 23));
    }
    
    public int searchInsert(int[] A, int target) {
        int low = 0, high = A.length-1;
        while(low<=high){
            int mid = (low+high)/2;
            if(A[mid] == target) return mid;
            else if(A[mid] > target) high = mid-1;
            else low = mid+1;
        }
        return low;
    }
}
