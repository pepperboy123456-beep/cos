/*
 * BinarySearchUnderstandReturn.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.russiandollenvelopes_lc354.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class BinarySearchUnderstandReturn {
    public static void main(String[] args) {
        BinarySearchUnderstandReturn obj = new BinarySearchUnderstandReturn();
        
        obj.test();
        obj.test4ParameterVersion();
    }
    
    // Returns the first index, that is greater than the key
    // If key > max element in array, then it returns a.length
    // So, the max value returned by this array, is a.length
    // https://www.tutorialspoint.com/java/util/arrays_binarysearch_int.htm
    public void test()
    {
        int[] a = {1, 4, 5, 6, 8, 10};
        
        int index = Arrays.binarySearch(a, 1);
        
        if(index < 0)
            System.out.println(-(index+1));
        else
            System.out.println(index);
    }
    
    // In case of the four parameter version, where you specify [start, end) the max value returned is, the end
    // Basically, it doesn't search the element at index:end, so worst could be end. Here, think like end==a.length
    // https://www.tutorialspoint.com/java/util/arrays_binarysearch_object_index.htm
    public void test4ParameterVersion()
    {
        int[] a = {1, 4, 5, 6, 8, 10};
        
        int index = Arrays.binarySearch(a, 0, 3, 10);
        
        if(index < 0)
            System.out.println(-(index+1));
        else
            System.out.println(index);
    }
}
