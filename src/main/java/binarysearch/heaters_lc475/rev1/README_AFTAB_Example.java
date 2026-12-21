/*
 * Example.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarysearch.heaters_lc475.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class README_AFTAB_Example {
    public static void main(String[] args) {
        README_AFTAB_Example obj = new README_AFTAB_Example();
        
        obj.testDuplicatesReturnsRandomPoint();
        System.out.println("");
        
        obj.testDifferentScenarios();
        System.out.println("");
        
        obj.testDifferentScenarios2();
    }
    
    public void testDuplicatesReturnsRandomPoint()
    {
        int[] a = {5, 5, 5, 5, 5};
        
        System.out.println(Arrays.binarySearch(a, 5));            
    }
    
    public void testDifferentScenarios()
    {
        int[] a = {1, 3, 5, 7, 8};
        
        for(int i = 0;i<10;i++)
        {
            int index = Arrays.binarySearch(a, i);
//            if(index < 0)
//                index = (index + 1)*-1;
            
            if(index < 0)
                index = (index*-1) -1 ;
            
            System.out.println(index);
        }
            
    }
    
    public void testDifferentScenarios2()
    {
        int[] a = {1, 5, 7};
        
        int index = Arrays.binarySearch(a, 4);//-2
        index = (index*-1) - 1;//1
        System.out.println(index);            
    }
}
