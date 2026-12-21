/*
 * ArrayComparator.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.basics;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 *
 */
public class ArrayComparator {
    public static void main(String[] args) {
        ArrayComparator obj = new ArrayComparator();
        
        obj.test();
    }
    
    public void test()
    {
        Integer[] a = {1, 5,3,7, 9,2,4,6,8};
        
        Arrays.sort(a, new Comparator<Integer>() {

            @Override
            public int compare(Integer o1, Integer o2) {
                return o1-o2;
            }
            
        });
        
        print(a);
    }
    
    public void print(Integer[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
