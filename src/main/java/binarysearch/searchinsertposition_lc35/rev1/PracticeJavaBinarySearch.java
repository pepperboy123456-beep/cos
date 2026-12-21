/*
 * SearchInsertPosition_LC35.java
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

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
/*
 * https://leetcode.com/problems/search-insert-position/
 */
public class PracticeJavaBinarySearch {
    public static void main( String[] args ) {
        int[] a = {10, 30, 50, 70, 90, 100};
        
        PracticeJavaBinarySearch obj = new PracticeJavaBinarySearch();
    }
    
    // O(n.log n)
    // This works only because the question states, "You may assume no duplicates in the array."
    // It wouldn't have worked with duplicates because, {5, 5, 5} , Arrays.binarySearch returns the index of 5
    // to be 1, whereas question wants you to insert at 0
    public int searchInsert(int[] nums, int target) {
        int index=  Arrays.binarySearch(nums, target);
        
        if(index >= 0)
            return index;
        return (index*-1) - 1;
    }
    
 
}
