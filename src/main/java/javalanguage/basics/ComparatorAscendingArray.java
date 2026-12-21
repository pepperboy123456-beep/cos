/*
 * ComparatorAscendingArray.java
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
public class ComparatorAscendingArray {
    public static void main(String[] args) {
        int[] a = {1, 3, 5, 2, 4};
        
        ComparatorAscendingArray obj = new ComparatorAscendingArray();
        
        obj.compare(a);
    }
    
    public void compare(int[] a)
    {
        Integer[] a1 = new Integer[a.length];
        for(int i = 0;i<a.length;i++)
            a1[i] = a[i];
        
        Arrays.sort(a1, new Comparator<Integer>(){
            @Override
            public int compare(Integer i1, Integer i2)
            {
                if(i1<i2)
                    return -1;//the default order of i1, i2 is okay
                else if(i1>i2)
                    return 1;//the default order of i1, i2 is not okay
                else
                    return 0;//don't care either way
            }
        });
        
        for(int i = 0;i<a.length;i++)
            System.out.print(a1[i] + " ");
    }
}
